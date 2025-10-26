package id.ac.smpn8bks.ardiansyah.githubrequest

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import id.ac.smpn8bks.ardiansyah.githubrequest.databinding.ActivityMainBinding
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Response
import java.io.IOException

class MainActivity : AppCompatActivity() {

    // Deklarasi ViewBinding
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Setup ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set listener untuk tombol btnGetInfo
        binding.btnGetInfo.setOnClickListener {
            // Ambil username dari EditText saat tombol diklik
            val username = binding.tvSearch.text.toString()

            if (username.isNotEmpty()) {
                runCode(username)
            } else {
                Toast.makeText(this, "Username tidak boleh kosong", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun runCode(username: String) {
        val client = OkHttpClient()
        val okHttpRequest = OkHttpRequest(client)

        // Gunakan username dari input pengguna untuk membuat URL
        val url = "https://api.github.com/users/$username"

        // Set teks ke "Loading..." sebelum request
        binding.tvUserInfo.text = "Loading data for $username..."

        okHttpRequest.GET(url, object : Callback {

            // Callback ini dieksekusi di THREAD LATAR BELAKANG
            override fun onFailure(call: Call, e: IOException) {
                // Gagal terhubung ke server
                // Untuk update UI, kita HARUS pindah ke Main Thread
                runOnUiThread {
                    binding.tvUserInfo.text = "Failed to execute: ${e.message}"
                    Toast.makeText(applicationContext, "Failed to execute", Toast.LENGTH_SHORT).show()
                }
            }

            // Callback ini dieksekusi di THREAD LATAR BELAKANG
            override fun onResponse(call: Call, response: Response) {
                val responseData = response.body?.string()

                // Untuk update UI, kita HARUS pindah ke Main Thread
                runOnUiThread {
                    if (response.isSuccessful) {
                        binding.tvUserInfo.text = responseData
                        Toast.makeText(applicationContext, "Response Success", Toast.LENGTH_SHORT).show()
                    } else {
                        binding.tvUserInfo.text = "User not found or Error: $responseData"
                    }
                }
            }
        })
    }
}