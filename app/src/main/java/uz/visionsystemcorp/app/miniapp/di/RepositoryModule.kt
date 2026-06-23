package uz.visionsystemcorp.app.miniapp.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import uz.visionsystemcorp.app.miniapp.data.repository_impl.AppRepositoryImpl
import uz.visionsystemcorp.app.miniapp.domain.repository.AppRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Binds
    @Singleton
    fun bindAppRepository(impl: AppRepositoryImpl): AppRepository
}