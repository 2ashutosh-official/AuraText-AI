package com.project.auratextai.di

import com.project.auratextai.data.repository.AIRepository
import com.project.auratextai.data.repository.AIRepositoryImpl
import com.project.auratextai.ui.viewmodel.RewriteViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<AIRepository> { AIRepositoryImpl(get()) }

    viewModel{
        RewriteViewModel(
            aiRepository = get()
        )
    }
}