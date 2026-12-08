package tw.edu.pu.csim.tcyang.intent_s1141706

import android.Manifest
import android.app.SearchManager
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

import tw.edu.pu.csim.tcyang.intent_s1141706.ui.theme.Intent_s1141706Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Intent_s1141706Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalPermissionsApi::class)

@Composable
fun MainScreen(modifier: Modifier = Modifier) {

    // 現在のContextを取得
    val context = LocalContext.current

    // カメラの権限状態を管理
    val cameraPermissionState = rememberPermissionState(
        Manifest.permission.CAMERA
    )

    Column(modifier = modifier) {

        // 最初の画面の文字
        Text(text = "這是第一個 Activity 畫面！")

        // 2つ目のActivityを開くボタン
        Button(onClick = {
            val intent = Intent(
                context,
                DetailActivity::class.java
            )
            context.startActivity(intent)
        }) {
            Text("開啟 DetailActivity")
        }

        // 16dpの空白
        Spacer(modifier = Modifier.height(16.dp))

        // 静宜大学のホームページを開くボタン
        Button(onClick = {

            val intent = Intent().apply {
                action = Intent.ACTION_VIEW
                data = Uri.parse("https://www.pu.edu.tw")
            }

            context.startActivity(intent)

        }) {
            Text("開啟 靜宜大學 首頁")
        }


        //(2) 寄發電子郵件
        Spacer(modifier = Modifier.height(16.dp))

// メールの件名
        val subject = Uri.encode("測試信")

// メールの本文
        val body = Uri.encode(
            "子青老師您好：\n\n我是修習 Android App 課程的學生"
        )

        Button(onClick = {

            val intent = Intent().apply {

                action = Intent.ACTION_SENDTO

                data = Uri.parse(
                    "mailto:tcyang@gm.pu.edu.tw?subject=$subject&body=$body"
                )
            }

            // エラーが起きる可能性のある処理を試す
            try {
                context.startActivity(intent)

            } catch (e: Exception) {

                // 対応するメールアプリがない場合
                Toast.makeText(
                    context,
                    "未找到支援的郵件應用程式",
                    Toast.LENGTH_SHORT
                ).show()
            }

        }) {
            Text("寄信給 子青老師")
        }


        //(3)搜尋Web資料
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val intent = Intent().apply {
                // 設定 Action 為系統網頁搜尋
                action = Intent.ACTION_WEB_SEARCH

                // 使用 SearchManager.QUERY 帶入搜尋關鍵字
                putExtra(SearchManager.QUERY, "楊子青")
            }
            try {
                context.startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(context,
                    "找不到支援搜尋的應用程式",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }) {
            Text("查詢：楊子青")
        }

        //(4) 查詢地圖
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val intent = Intent().apply {
                action = Intent.ACTION_VIEW
                // 設定 geo 協定 與 緯度,經度座標
                data = Uri.parse("geo:0,0?q=台中市沙鹿區台灣大道七段200號")
            }

            try {
                context.startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(context, "未找到支援地圖的應用程式", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("開啟地圖位置")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val intent = Intent().apply {
                action = Settings.ACTION_APPLICATION_DETAILS_SETTINGS
                data = Uri.fromParts(
                    "package",
                    context.packageName,
                    null
                )
            }
            context.startActivity(intent)
        }) {
            Text("開啟本 App 設定頁")
        }

        // カメラの権限確認
        Spacer(modifier = Modifier.height(16.dp))

        if (cameraPermissionState.status.isGranted) {

            Text("✅ 權限已允許，可以使用相機！")

        } else {

            Button(
                onClick = {
                    cameraPermissionState.launchPermissionRequest()
                }
            ) {
                Text("請求相機權限")
            }
        }


    }
}
