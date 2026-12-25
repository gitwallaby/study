package com.gitwallaby.study;

import android.graphics.Color;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.SystemBarStyle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        registerPlugin(AcAuthPlugin.class);
        registerPlugin(AcFilePlugin.class);
        registerPlugin(StudyGeminiPlugin.class);
        super.onCreate(savedInstanceState);
        // 起動直後は暗い配色に合わせて時計や電池の印を明るい色にする(明るい配色のときは、ページの部品 Theme が切り替える)
        EdgeToEdge.enable(this, SystemBarStyle.dark(Color.TRANSPARENT), SystemBarStyle.dark(Color.TRANSPARENT));
        // 端末の「戻る」は、画面の中で1つ前に戻る。戻る先が無ければ、いつもどおりアプリを閉じる
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (getBridge() != null && getBridge().getWebView().canGoBack()) {
                    getBridge().getWebView().goBack();
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }
}
