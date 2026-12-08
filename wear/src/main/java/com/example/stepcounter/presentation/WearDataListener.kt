package com.example.stepcounter.presentation

import android.annotation.SuppressLint
import com.google.android.gms.wearable.DataClient
import com.google.android.gms.wearable.DataEvent
import com.google.android.gms.wearable.DataEventBuffer
import com.google.android.gms.wearable.DataMapItem

class WearDataListener (
    private val onStepsGoalChanged: (Int) -> Unit
): DataClient.OnDataChangedListener {

    @SuppressLint("VisibleForTests")
    override fun onDataChanged(dataEvent: DataEventBuffer) {
        dataEvent.forEach { event ->
            if (event.type == DataEvent.TYPE_CHANGED && event.dataItem.uri.path == FITNESS_GOALS_PATH) {
                val dataMap = DataMapItem.fromDataItem(event.dataItem).dataMap
                onStepsGoalChanged(dataMap.getInt(STEPS_GOAL_KEY, 10000))
            }
        }
    }
}