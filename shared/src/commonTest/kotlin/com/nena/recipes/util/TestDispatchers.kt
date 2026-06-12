package com.nena.recipes.util

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/** Mantém um coletor ativo para que StateFlows com WhileSubscribed iniciem o upstream. */
fun <T> CoroutineScope.keepCollecting(flow: StateFlow<T>) {
    launch { flow.collect {} }
}
