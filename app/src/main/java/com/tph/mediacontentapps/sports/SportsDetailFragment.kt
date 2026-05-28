package com.tph.mediacontentapps.sports

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.tph.mediacontentapps.R
import com.tph.mediacontentapps.database.AppDatabase
import com.tph.mediacontentapps.database.BookmarkEntity
import com.tph.mediacontentapps.databinding.FragmentSportsDetailBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SportsDetailFragment : Fragment() {

    private var _binding: FragmentSportsDetailBinding? = null
    private val binding get() = _binding!!

    private lateinit var relatedAdapter: NewsAdapter
    private var currentItem: NewsItem? = null
    private var isCurrentlyBookmarked = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSportsDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val itemId = arguments?.getInt(ARG_ITEM_ID) ?: -1
        val item = SportsData.getItemById(itemId)

        if (item == null) {
            Toast.makeText(requireContext(), "Story not found", Toast.LENGTH_SHORT).show()
            parentFragmentManager.popBackStack()
            return
        }

        currentItem = item
        showStory(item)
        checkBookmarkStatus(item)
    }

    private fun showStory(item: NewsItem) {
        binding.imgStory.setBackgroundColor(Color.parseColor(item.imageColor))
        binding.txtTitle.text = item.title
        binding.txtCategory.text = item.category
        binding.txtDescription.text = item.description

        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        binding.btnBookmark.setOnClickListener {
            toggleBookmark()
        }

        relatedAdapter = NewsAdapter { relatedItem ->
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, newInstance(relatedItem.id))
                .addToBackStack(null)
                .commit()
        }

        binding.rvRelatedStories.layoutManager = LinearLayoutManager(requireContext())
        binding.rvRelatedStories.adapter = relatedAdapter
        binding.rvRelatedStories.isNestedScrollingEnabled = false

        relatedAdapter.submitList(SportsData.getRelatedStories(item))
    }

    private fun checkBookmarkStatus(item: NewsItem) {
        val database = AppDatabase.getDatabase(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            isCurrentlyBookmarked = withContext(Dispatchers.IO) {
                database.bookmarkDao().isBookmarked(item.id)
            }

            updateBookmarkButton()
        }
    }

    private fun toggleBookmark() {
        val item = currentItem ?: return
        val database = AppDatabase.getDatabase(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            if (isCurrentlyBookmarked) {
                withContext(Dispatchers.IO) {
                    database.bookmarkDao().deleteBookmark(item.id)
                }

                isCurrentlyBookmarked = false
                Toast.makeText(requireContext(), "Bookmark removed", Toast.LENGTH_SHORT).show()
            } else {
                val bookmark = BookmarkEntity(
                    storyId = item.id,
                    title = item.title,
                    category = item.category,
                    description = item.description,
                    imageColor = item.imageColor
                )

                withContext(Dispatchers.IO) {
                    database.bookmarkDao().insertBookmark(bookmark)
                }

                isCurrentlyBookmarked = true
                Toast.makeText(requireContext(), "Story bookmarked", Toast.LENGTH_SHORT).show()
            }

            updateBookmarkButton()
        }
    }

    private fun updateBookmarkButton() {
        binding.btnBookmark.text = if (isCurrentlyBookmarked) {
            "Remove Bookmark"
        } else {
            "Bookmark Story"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_ITEM_ID = "item_id"

        fun newInstance(itemId: Int): SportsDetailFragment {
            val fragment = SportsDetailFragment()
            fragment.arguments = Bundle().apply {
                putInt(ARG_ITEM_ID, itemId)
            }
            return fragment
        }
    }
}