# QC Viewer APK — GitHub Actions Build Guide

## এই project কী করে?
আপনার Google Sheet (QC Standard) কে একটা Android App-এ দেখাবে।
- 📱 Mobile-optimized view
- 🖥 Full spreadsheet view  
- 🔄 Pull-to-refresh (নিচে টান দিলে refresh হবে)
- ↗ Browser-এ open করার option

---

## ধাপে ধাপে APK বানানো

### ধাপ ১ — GitHub Account
1. https://github.com এ যান
2. **Sign up** করুন (free) অথবা login করুন

### ধাপ ২ — New Repository তৈরি
1. উপরে ডানে **+** বাটন → **New repository**
2. Repository name: `qc-viewer-app`
3. **Private** select করুন (sheet URL গোপন রাখতে)
4. **Create repository** চাপুন

### ধাপ ৩ — ফাইল Upload
1. Repository-তে **Add file** → **Upload files** চাপুন
2. এই zip ফাইলটা extract করুন
3. সব ফাইল ও folder drag করে upload করুন
4. **Commit changes** চাপুন

> ⚠️ গুরুত্বপূর্ণ: `.github` folder-সহ সব ফাইল upload করতে হবে!

### ধাপ ৪ — Build শুরু হবে Automatically
1. Upload করার পরেই build শুরু হয়ে যাবে
2. **Actions** tab-এ click করুন
3. "Build QC Viewer APK" workflow দেখবেন
4. ৩-৫ মিনিট অপেক্ষা করুন ✅ হবে

### ধাপ ৫ — APK Download
1. Actions → সবচেয়ে নতুন workflow run-এ click করুন
2. নিচে **Artifacts** section দেখবেন
3. **QC-Viewer-APK** download করুন
4. Zip extract করুন → `app-release-unsigned.apk` পাবেন

### ধাপ ৬ — মোবাইলে Install
1. APK ফাইলটা মোবাইলে transfer করুন (WhatsApp/Drive/USB)
2. Settings → Security → **Unknown sources** enable করুন
3. APK file tap করুন → Install

---

## ভবিষ্যতে Update করতে
শুধু `MainActivity.java`-তে URL বদলে দিন এবং commit করুন।
GitHub automatically নতুন APK build করবে।

---

## সমস্যা হলে
Actions tab-এ red ✗ দেখলে — workflow-এর উপর click করে error দেখুন।
সাধারণ সমস্যা: `.github` folder upload না হওয়া।
