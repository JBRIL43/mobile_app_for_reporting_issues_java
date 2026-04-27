# Project Progress: A Mobile App for Reporting and Tracking Campus Issues

---

## Activity 1: MainActivity (Entry Screen)

**1. Template Name:** Empty Activity (Customized)
**2. Activity Name:** MainActivity
**3. Is this Activity a launcher Activity?** YES
**4. How many xmlns (xml name spaces) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 3
   * **II. List:**
     * `xmlns:android="http://schemas.android.com/apk/res/android"`
     * `xmlns:app="http://schemas.android.com/apk/res-auto"`
     * `xmlns:tools="http://schemas.android.com/tools"`
**5. Name of the Activity’s root layout:** androidx.constraintlayout.widget.ConstraintLayout
**6. How many root layout(s) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 1
   * **II. List:** androidx.constraintlayout.widget.ConstraintLayout
**7. How many inner layout(s) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 0
   * **II. List:** None
**8. How many total View Groups (layouts) are there in your activity’s xml file? List all (if any)?**
   * **I. Total VGs (Layouts):** 1
   * **II. List:** androidx.constraintlayout.widget.ConstraintLayout
**9. How many total views are there in your activity’s xml file? List all (if any)?**
   * **I. Total Views:** 4
   * **II. List:** ImageView (Logo), TextView (Welcome), TextView (Description), MaterialButton (Get Started)
**10. Which technique of UI design have you used to design this Activity’s layout?**
   * **I. Hand Coding**

---

## Activity 2: ReportActivity (Core Feature)

**1. Template Name:** Custom Form Layout (Based on UI Design)
**2. Activity Name:** ReportActivity
**3. Is this Activity a launcher Activity?** NO
**4. How many xmlns (xml name spaces) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 3
   * **II. List:**
     * `xmlns:android="http://schemas.android.com/apk/res/android"`
     * `xmlns:app="http://schemas.android.com/apk/res-auto"`
     * `xmlns:tools="http://schemas.android.com/tools"`
**5. Name of the Activity’s root layout:** androidx.constraintlayout.widget.ConstraintLayout
**6. How many root layout(s) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 1
   * **II. List:** androidx.constraintlayout.widget.ConstraintLayout
**7. How many inner layout(s) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 3
   * **II. List:** LinearLayout (Header), ScrollView (Form Content), LinearLayout (Bottom Action)
**8. How many total View Groups (layouts) are there in your activity’s xml file? List all (if any)?**
   * **I. Total VGs (Layouts):** 5
   * **II. List:** ConstraintLayout (Root), LinearLayout (Header), ScrollView, LinearLayout (Inside ScrollView), LinearLayout (Bottom)
**9. How many total views are there in your activity’s xml file? List all (if any)?**
   * **I. Total Views:** 14
   * **II. List:** 8 TextViews (including Logo 'H'), 2 EditTexts, 3 MaterialButtons (Add Photo, GPS, Submit), 1 Divider View
**10. Which technique of UI design have you used to design this Activity’s layout?**
   * **I. Hand Coding**

---

## Activity 3: SummaryActivity (Review Screen)

**1. Template Name:** Review Screen
**2. Activity Name:** SummaryActivity
**3. Is this Activity a launcher Activity?** NO
**4. How many xmlns (xml name spaces) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 2
   * **II. List:**
     * `xmlns:android="http://schemas.android.com/apk/res/android"`
     * `xmlns:app="http://schemas.android.com/apk/res-auto"`
**5. Name of the Activity’s root layout:** androidx.constraintlayout.widget.ConstraintLayout
**6. How many root layout(s) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 1
   * **II. List:** androidx.constraintlayout.widget.ConstraintLayout
**7. How many inner layout(s) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 4
   * **II. List:** LinearLayout (Header), ScrollView, LinearLayout (Inside ScrollView), LinearLayout (Bottom Actions)
**8. How many total View Groups (layouts) are there in your activity’s xml file? List all (if any)?**
   * **I. Total VGs (Layouts):** 5
   * **II. List:** ConstraintLayout (Root), LinearLayout (Header), ScrollView, LinearLayout (Inside ScrollView), LinearLayout (Bottom Actions)
**9. How many total views are there in your activity’s xml file? List all (if any)?**
   * **I. Total Views:** 12
   * **II. List:** 9 TextViews (Logo "S", Title, 3 Labels, 3 Values), 1 ImageView, 2 MaterialButtons
**10. Which technique of UI design have you used to design this Activity’s layout?**
   * **I. Hand Coding**

---

## Activity 4: SuccessActivity (Confirmation Screen)

**1. Template Name:** Success/Confirmation Screen
**2. Activity Name:** SuccessActivity
**3. Is this Activity a launcher Activity?** NO
**4. How many xmlns (xml name spaces) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 2
   * **II. List:**
     * `xmlns:android="http://schemas.android.com/apk/res/android"`
     * `xmlns:app="http://schemas.android.com/apk/res-auto"`
**5. Name of the Activity’s root layout:** androidx.constraintlayout.widget.ConstraintLayout
**6. How many root layout(s) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 1
   * **II. List:** androidx.constraintlayout.widget.ConstraintLayout
**7. How many inner layout(s) are there in your activity’s xml file? List all (if any)?**
   * **I. How many?** 3
   * **II. List:** FrameLayout (for Icon), CardView (for Info), LinearLayout (for Footer)
**8. How many total View Groups (layouts) are there in your activity’s xml file? List all (if any)?**
   * **I. Total VGs (Layouts):** 4
   * **II. List:** ConstraintLayout (Root), FrameLayout, CardView, LinearLayout (Footer)
**9. How many total views are there in your activity’s xml file? List all (if any)?**
   * **I. Total Views:** 10
   * **II. List:** Icon Image, 5 TextViews (Title, Subtitle, SMS Status, Info Text, Footer Text), 1 Divider, 1 MaterialButton (Back Home), Info Icon, Tracking ID TextView
**10. Which technique of UI design have you used to design this Activity’s layout?**
   * **I. Hand Coding**
