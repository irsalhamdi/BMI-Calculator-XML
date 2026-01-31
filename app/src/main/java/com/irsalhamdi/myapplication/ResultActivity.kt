package com.irsalhamdi.myapplication

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class ResultActivity : AppCompatActivity() {

    private lateinit var rv: RecyclerView
    private var loading: ProgressBar? = null
    private lateinit var adapter: TemanAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val hasil = findViewById<TextView>(R.id.textViewHasil)
        rv = findViewById(R.id.rvTeman)
        loading = findViewById(R.id.loadingBar)
        rv.layoutManager = LinearLayoutManager(this)

        // Mengambil data yang dikirim dari MainActivity
        val namaDiterima = intent.getStringExtra("NAMA_USER") ?: ""
        hasil.text = getString(R.string.sapaan_hasil, namaDiterima)

        // Ambil data dari internet
        ambilDataDariInternet()
    }

    private fun ambilDataDariInternet() {
        Log.d("API_DEBUG", "Memulai request ke internet...")
        loading?.visibility = View.VISIBLE
        
        val retrofit = Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(ApiService::class.java)

        service.getTemanDariInternet().enqueue(object : Callback<List<Teman>> {
            override fun onResponse(call: Call<List<Teman>>, response: Response<List<Teman>>) {
                loading?.visibility = View.GONE
                Log.d("API_DEBUG", "Response received!")
                Log.d("API_DEBUG", "Status Code: ${response.code()}")
                Log.d("API_DEBUG", "Is Successful: ${response.isSuccessful}")
                
                if (response.isSuccessful && response.body() != null) {
                    val dataInternet = response.body()!!
                    Log.d("API_DEBUG", "Data size: ${dataInternet.size}")
                    
                    // Logging data yang diterima
                    for (teman in dataInternet) {
                        Log.d("API_DEBUG", "Item: Nama = ${teman.nama}, Status = ${teman.status}")
                    }
                    
                    adapter = TemanAdapter(dataInternet)
                    rv.adapter = adapter
                } else {
                    val errorMsg = response.errorBody()?.string()
                    Log.e("API_DEBUG", "Response error: $errorMsg")
                }
            }

            override fun onFailure(call: Call<List<Teman>>, t: Throwable) {
                loading?.visibility = View.GONE
                Log.e("API_DEBUG", "Request Failed!")
                Log.e("API_DEBUG", "Error: ${t.message}")
                t.printStackTrace()
                Toast.makeText(this@ResultActivity, "Gagal ambil data: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
