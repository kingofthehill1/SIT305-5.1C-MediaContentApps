package com.tph.mediacontentapps.istream

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.tph.mediacontentapps.R
import com.tph.mediacontentapps.database.AppDatabase
import com.tph.mediacontentapps.database.PlaylistEntity
import com.tph.mediacontentapps.databinding.FragmentStreamHomeBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class StreamHomeFragment : Fragment() {

    private var _binding: FragmentStreamHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var sessionManager: SessionManager
    private var currentValidUrl: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStreamHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        sessionManager = SessionManager(requireContext())

        if (!sessionManager.isLoggedIn()) {
            openLogin()
            return
        }

        binding.txtWelcome.text = "Welcome, ${sessionManager.getFullName()}"

        binding.webYoutubePlayer.settings.javaScriptEnabled = true
        binding.webYoutubePlayer.settings.domStorageEnabled = true
        binding.webYoutubePlayer.webViewClient = WebViewClient()
        binding.webYoutubePlayer.webChromeClient = WebChromeClient()

        val selectedUrl = arguments?.getString(ARG_VIDEO_URL).orEmpty()
        if (selectedUrl.isNotEmpty()) {
            binding.edtYoutubeUrl.setText(selectedUrl)
            loadVideo(selectedUrl)
        }

        binding.btnPlay.setOnClickListener {
            val url = binding.edtYoutubeUrl.text.toString().trim()
            loadVideo(url)
        }

        binding.btnAddToPlaylist.setOnClickListener {
            addCurrentUrlToPlaylist()
        }

        binding.btnMyPlaylist.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, PlaylistFragment())
                .addToBackStack(null)
                .commit()
        }

        binding.btnLogout.setOnClickListener {
            sessionManager.logout()
            Toast.makeText(requireContext(), "Logged out", Toast.LENGTH_SHORT).show()
            openLogin()
        }
    }

    private fun loadVideo(url: String) {
        val videoId = YoutubeHelper.extractVideoId(url)

        if (videoId == null) {
            Toast.makeText(requireContext(), "Invalid YouTube URL", Toast.LENGTH_SHORT).show()
            return
        }

        currentValidUrl = url
        val html = YoutubeHelper.buildIframeHtml(videoId)

        binding.webYoutubePlayer.loadDataWithBaseURL(
            "https://www.youtube.com",
            html,
            "text/html",
            "UTF-8",
            null
        )
    }

    private fun addCurrentUrlToPlaylist() {
        val typedUrl = binding.edtYoutubeUrl.text.toString().trim()
        val videoId = YoutubeHelper.extractVideoId(typedUrl)

        if (videoId == null) {
            Toast.makeText(requireContext(), "Enter a valid YouTube URL first", Toast.LENGTH_SHORT).show()
            return
        }

        val database = AppDatabase.getDatabase(requireContext())
        val userId = sessionManager.getUserId()

        viewLifecycleOwner.lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                database.playlistDao().insertPlaylistItem(
                    PlaylistEntity(
                        userOwnerId = userId,
                        videoUrl = typedUrl
                    )
                )
            }

            currentValidUrl = typedUrl
            Toast.makeText(requireContext(), "Added to playlist", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openLogin() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, LoginFragment())
            .commit()
    }

    override fun onDestroyView() {
        binding.webYoutubePlayer.stopLoading()
        binding.webYoutubePlayer.loadUrl("about:blank")
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_VIDEO_URL = "video_url"

        fun newInstance(videoUrl: String): StreamHomeFragment {
            val fragment = StreamHomeFragment()
            fragment.arguments = Bundle().apply {
                putString(ARG_VIDEO_URL, videoUrl)
            }
            return fragment
        }
    }
}