package com.example.kartbot

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.kartbot.databinding.FragmentConnexionBinding
import com.google.firebase.auth.FirebaseAuth

class LoginFragment : Fragment() {

    private var _binding: FragmentConnexionBinding? = null
    private val binding get() = _binding!!

    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentConnexionBinding.inflate(inflater, container, false)

        auth = FirebaseAuth.getInstance()

        binding.loginBtn.setOnClickListener {

            val email = binding.email.text.toString()
            val password = binding.password.text.toString()

            if(email.isEmpty() || password.isEmpty()){
                Toast.makeText(context,"Veuillez remplir tous les champs",Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email,password)
                .addOnCompleteListener { task ->

                    if(task.isSuccessful){
                        Toast.makeText(context,"Connexion réussie",Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context,"Erreur de connexion",Toast.LENGTH_SHORT).show()
                    }

                }
        }

        binding.goRegister.setOnClickListener {

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, RegisterFragment())
                .addToBackStack(null)
                .commit()

        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}