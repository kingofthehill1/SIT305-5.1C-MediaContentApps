package com.tph.mediacontentapps.sports

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.tph.mediacontentapps.R
import com.tph.mediacontentapps.database.AppDatabase
import com.tph.mediacontentapps.database.BookmarkEntity
import com.tph.mediacontentapps.databinding.FragmentBookmarksBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class BookmarksFragment : Fragment() {

    private var _binding: FragmentBookmarksBinding? = null
    private val binding get() = _binding!!

    private lateinit var bookmarkAdapter: NewsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookmarksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        bookmarkAdapter = NewsAdapter { item ->
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, SportsDetailFragment.newInstance(item.id))
                .addToBackStack(null)
                .commit()
        }

        binding.rvBookmarks.layoutManager = LinearLayoutManager(requireContext())
        binding.rvBookmarks.adapter = bookmarkAdapter

        loadBookmarks()
    }

    private fun loadBookmarks() {
        val database = AppDatabase.getDatabase(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            val bookmarks = withContext(Dispatchers.IO) {
                database.bookmarkDao().getAllBookmarks()
            }

            val newsItems = bookmarks.map { it.toNewsItem() }

            bookmarkAdapter.submitList(newsItems)
            binding.txtEmpty.visibility = if (newsItems.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun BookmarkEntity.toNewsItem(): NewsItem {
        return NewsItem(
            id = storyId,
            title = title,
            category = category,
            description = description,
            imageColor = imageColor
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}