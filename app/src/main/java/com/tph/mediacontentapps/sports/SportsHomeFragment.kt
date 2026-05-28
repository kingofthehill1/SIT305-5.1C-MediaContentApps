package com.tph.mediacontentapps.sports

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.tph.mediacontentapps.R
import com.tph.mediacontentapps.databinding.FragmentSportsHomeBinding

class SportsHomeFragment : Fragment() {

    private var _binding: FragmentSportsHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var featuredAdapter: FeaturedMatchAdapter
    private lateinit var latestAdapter: NewsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSportsHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        setupRecyclerViews()
        setupFilters()
        showNews(SportsData.newsItems)
    }

    private fun setupRecyclerViews() {
        featuredAdapter = FeaturedMatchAdapter { item ->
            openDetail(item)
        }

        latestAdapter = NewsAdapter { item ->
            openDetail(item)
        }

        binding.rvFeaturedMatches.layoutManager = LinearLayoutManager(
            requireContext(),
            LinearLayoutManager.HORIZONTAL,
            false
        )
        binding.rvFeaturedMatches.adapter = featuredAdapter

        binding.rvLatestNews.layoutManager = LinearLayoutManager(requireContext())
        binding.rvLatestNews.adapter = latestAdapter
        binding.rvLatestNews.isNestedScrollingEnabled = false
    }

    private fun setupFilters() {
        binding.edtSearch.addTextChangedListener { text ->
            filterNews(text?.toString().orEmpty())
        }

        binding.btnAll.setOnClickListener {
            binding.edtSearch.setText("")
            showNews(SportsData.newsItems)
        }

        binding.btnFootball.setOnClickListener {
            binding.edtSearch.setText("Football")
        }

        binding.btnBasketball.setOnClickListener {
            binding.edtSearch.setText("Basketball")
        }

        binding.btnCricket.setOnClickListener {
            binding.edtSearch.setText("Cricket")
        }

        binding.btnBookmarks.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, BookmarksFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    private fun filterNews(query: String) {
        val cleanQuery = query.trim().lowercase()

        if (cleanQuery.isEmpty()) {
            showNews(SportsData.newsItems)
            return
        }

        val filteredItems = SportsData.newsItems.filter {
            it.category.lowercase().contains(cleanQuery) ||
                    it.title.lowercase().contains(cleanQuery)
        }

        showNews(filteredItems)
    }

    private fun showNews(items: List<NewsItem>) {
        featuredAdapter.submitList(items.take(4))
        latestAdapter.submitList(items)
        binding.txtEmpty.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun openDetail(item: NewsItem) {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, SportsDetailFragment.newInstance(item.id))
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}