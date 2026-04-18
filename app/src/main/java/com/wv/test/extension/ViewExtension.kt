package com.wv.test.extension

import android.view.View
import com.wv.test.util.DebounceOnClickListener

fun View.setOnClickListener(debounceInterval: Long, listenerBlock: (View) -> Unit) =
    setOnClickListener(DebounceOnClickListener(debounceInterval, listenerBlock))
