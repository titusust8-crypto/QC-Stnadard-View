package com.qcviewer.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

public class MainActivity extends AppCompatActivity {

    private static final String SHEET_URL_MOBILE =
        "https://docs.google.com/spreadsheets/d/19oFIjJvmMPkw_HdKluMzut1JhEMulCunJXBFx98rNrY/htmlview?gid=1333266156";
    private static final String SHEET_URL_FULL =
        "https://docs.google.com/spreadsheets/d/19oFIjJvmMPkw_HdKluMzut1JhEMulCunJXBFx98rNrY/edit?gid=1333266156&rm=minimal";

    private WebView webView;
    private SwipeRefreshLayout swipeRefresh;
    private ProgressBar progressBar;
    private TextView tabMobile, tabFull, statusText;
    private boolean isMobileView = true;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Status bar color
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(Color.parseColor("#1a73e8"));

        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);
        swipeRefresh = findViewById(R.id.swipeRefresh);
        progressBar = findViewById(R.id.progressBar);
        tabMobile = findViewById(R.id.tabMobile);
        tabFull = findViewById(R.id.tabFull);
        statusText = findViewById(R.id.statusText);

        // WebView settings
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setUserAgentString(settings.getUserAgentString() + " QCViewer/1.0");

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                progressBar.setProgress(newProgress);
                if (newProgress == 100) {
                    progressBar.setVisibility(View.GONE);
                    swipeRefresh.setRefreshing(false);
                    statusText.setText("✓  Connected");
                } else {
                    progressBar.setVisibility(View.VISIBLE);
                    statusText.setText("Loading...");
                }
            }
        });

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String url = request.getUrl().toString();
                // Keep Google Sheets URLs in app, open others in browser
                if (url.contains("docs.google.com") || url.contains("accounts.google.com")) {
                    return false;
                }
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                return true;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                swipeRefresh.setRefreshing(false);
            }
        });

        // Swipe to refresh
        swipeRefresh.setColorSchemeColors(Color.parseColor("#1a73e8"));
        swipeRefresh.setOnRefreshListener(() -> webView.reload());

        // Tab buttons
        tabMobile.setOnClickListener(v -> switchToMobile());
        tabFull.setOnClickListener(v -> switchToFull());

        // Refresh button
        findViewById(R.id.btnRefresh).setOnClickListener(v -> {
            webView.reload();
            Toast.makeText(this, "Refreshing...", Toast.LENGTH_SHORT).show();
        });

        // Open in browser button
        findViewById(R.id.btnOpenBrowser).setOnClickListener(v -> {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(SHEET_URL_FULL)));
        });

        // Load default view
        switchToMobile();
    }

    private void switchToMobile() {
        isMobileView = true;
        tabMobile.setSelected(true);
        tabFull.setSelected(false);
        tabMobile.setTextColor(Color.WHITE);
        tabFull.setTextColor(Color.parseColor("#AACCFF"));
        webView.loadUrl(SHEET_URL_MOBILE);
    }

    private void switchToFull() {
        isMobileView = false;
        tabMobile.setSelected(false);
        tabFull.setSelected(true);
        tabMobile.setTextColor(Color.parseColor("#AACCFF"));
        tabFull.setTextColor(Color.WHITE);
        webView.loadUrl(SHEET_URL_FULL);
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
