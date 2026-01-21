package com.fortune.studentprofileapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.fortune.studentprofileapp.ui.StudentAppNavigation
import com.fortune.studentprofileapp.ui.theme.StudentProfileAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudentProfileAppTheme {
                StudentAppNavigation()
            }
        }
    }
}
