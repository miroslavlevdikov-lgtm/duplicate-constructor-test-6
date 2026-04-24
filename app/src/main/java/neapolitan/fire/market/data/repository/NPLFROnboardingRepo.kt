package neapolitan.fire.market.data.repository

import neapolitan.fire.market.data.datastore.NPLFROnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class NPLFROnboardingRepo(
    private val nplfrOnboardingStoreManager: NPLFROnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return nplfrOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            nplfrOnboardingStoreManager.setOnboardedState(state)
        }
    }
}