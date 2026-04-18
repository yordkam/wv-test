package com.wv.test.feature.main

import android.content.res.Configuration
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.wv.test.feature.main.RetryLoadViewHolder
import com.wv.test.databinding.ActivityMainBinding
import com.wv.test.service.ApiStatus

class MainActivity : AppCompatActivity(),
    RetryLoadViewHolder.OnRetryLoadDataListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var mainVm: MainViewModel
    private lateinit var mainDataAdapter: MainDataAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewModel()
        setupRecyclerView()
        setEvent()
    }

    override fun onRetryLoadData() {
        mainVm.loadSampleData()
    }

    private fun setupViewModel() {
        mainVm = ViewModelProvider(this, MainViewModelFactory())[MainViewModel::class.java]
        with(mainVm) {
            mainUILiveData.observe(this@MainActivity) { uiData ->
                uiData?.apply {
                    binding.swipeRefreshMain.isRefreshing = isLoading

                    when (apiStatus) {
                        ApiStatus.SUCCESS.alias ->
                            mainDataAdapter.updateItems(contents ?: emptyList())

                        ApiStatus.FAIL.alias -> mainDataAdapter.appendRetryItem()
                    }
                }
            }

            loadSampleData()
        }
    }

    private fun setupRecyclerView() {
        mainDataAdapter = MainDataAdapter(retryLoadDataListener = this)

        val linearLayoutManager = LinearLayoutManager(this)
            .apply { orientation = LinearLayoutManager.VERTICAL }

        binding.recyclerMain.apply {
            layoutManager = linearLayoutManager
            adapter = mainDataAdapter
        }
    }

    private fun setEvent() {
        binding.apply {
            swipeRefreshMain.setOnRefreshListener { mainVm.loadSampleData() }
            fabToggleTheme.setOnClickListener { toggleTheme() }
        }
    }

    private fun toggleTheme() {
        val currentNightMode =
            resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK

        when (currentNightMode) {
            Configuration.UI_MODE_NIGHT_YES ->
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)

            Configuration.UI_MODE_NIGHT_NO ->
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        }
    }
}