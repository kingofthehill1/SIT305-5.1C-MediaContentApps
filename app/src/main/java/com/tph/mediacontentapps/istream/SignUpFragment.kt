package com.tph.mediacontentapps.istream

import android.database.sqlite.SQLiteConstraintException
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.tph.mediacontentapps.database.AppDatabase
import com.tph.mediacontentapps.database.UserEntity
import com.tph.mediacontentapps.databinding.FragmentSignupBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SignUpFragment : Fragment() {

    private var _binding: FragmentSignupBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSignupBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.btnCreateAccount.setOnClickListener {
            createAccount()
        }

        binding.btnBackToLogin.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    private fun createAccount() {
        val fullName = binding.edtFullName.text.toString().trim()
        val username = binding.edtUsername.text.toString().trim()
        val password = binding.edtPassword.text.toString().trim()
        val confirmPassword = binding.edtConfirmPassword.text.toString().trim()

        if (fullName.isEmpty() || username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(requireContext(), "Complete all fields", Toast.LENGTH_SHORT).show()
            return
        }

        if (password != confirmPassword) {
            Toast.makeText(requireContext(), "Passwords do not match", Toast.LENGTH_SHORT).show()
            return
        }

        val database = AppDatabase.getDatabase(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    database.userDao().insertUser(
                        UserEntity(
                            fullName = fullName,
                            username = username,
                            password = password
                        )
                    )
                }

                Toast.makeText(requireContext(), "Account created", Toast.LENGTH_SHORT).show()
                parentFragmentManager.popBackStack()

            } catch (e: SQLiteConstraintException) {
                Toast.makeText(requireContext(), "Username already exists", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}