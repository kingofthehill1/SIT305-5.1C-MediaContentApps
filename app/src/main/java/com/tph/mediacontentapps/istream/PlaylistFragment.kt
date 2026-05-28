package com.tph.mediacontentapps.istream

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
import com.tph.mediacontentapps.databinding.FragmentPlaylistBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PlaylistFragment : Fragment() {

    private var _binding: FragmentPlaylistBinding? = null
    private val binding get() = _binding!!

    private lateinit var sessionManager: SessionManager
    private lateinit var playlistAdapter: PlaylistAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlaylistBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        sessionManager = SessionManager(requireContext())

        if (!sessionManager.isLoggedIn()) {
            openLogin()
            return
        }

        binding.txtPlaylistTitle.text = "${sessionManager.getFullName()}'s Playlist"

        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        binding.btnLogout.setOnClickListener {
            sessionManager.logout()
            Toast.makeText(requireContext(), "Logged out", Toast.LENGTH_SHORT).show()
            openLogin()
        }

        playlistAdapter = PlaylistAdapter { item ->
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, StreamHomeFragment.newInstance(item.videoUrl))
                .addToBackStack(null)
                .commit()
        }

        binding.rvPlaylist.layoutManager = LinearLayoutManager(requireContext())
        binding.rvPlaylist.adapter = playlistAdapter

        loadPlaylist()
    }

    private fun loadPlaylist() {
        val database = AppDatabase.getDatabase(requireContext())
        val userId = sessionManager.getUserId()

        viewLifecycleOwner.lifecycleScope.launch {
            val playlistItems = withContext(Dispatchers.IO) {
                database.playlistDao().getPlaylistForUser(userId)
            }

            playlistAdapter.submitList(playlistItems)
            binding.txtEmpty.visibility = if (playlistItems.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun openLogin() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, LoginFragment())
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}