package com.adspace.dietplanapp;

import android.content.Context;
import android.content.SharedPreferences;

public final class UserPrefs {
    private static final String PREF_NAME = "diet_plan_prefs";

    private static final String KEY_REGISTERED = "registered";
    private static final String KEY_FIRST_NAME = "first_name";
    private static final String KEY_LAST_NAME = "last_name";
    private static final String KEY_GENDER = "gender";
    private static final String KEY_AGE = "age";
    private static final String KEY_HEIGHT_CM = "height_cm";
    private static final String KEY_WEIGHT_KG = "weight_kg";
    private static final String KEY_PHONE = "phone";

    private UserPrefs() {}

    private static SharedPreferences prefs(Context ctx) {
        return ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static void saveIdentity(Context ctx, String firstName, String lastName, String gender) {
        prefs(ctx).edit()
                .putString(KEY_FIRST_NAME, firstName.trim())
                .putString(KEY_LAST_NAME, lastName.trim())
                .putString(KEY_GENDER, gender)
                .apply();
    }

    public static void saveMetrics(Context ctx, int age, float heightCm, float weightKg, String phone) {
        prefs(ctx).edit()
                .putInt(KEY_AGE, age)
                .putFloat(KEY_HEIGHT_CM, heightCm)
                .putFloat(KEY_WEIGHT_KG, weightKg)
                .putString(KEY_PHONE, phone.trim())
                .putBoolean(KEY_REGISTERED, true)
                .apply();
    }

    public static boolean isRegistered(Context ctx) {
        return prefs(ctx).getBoolean(KEY_REGISTERED, false);
    }

    public static String getFirstName(Context ctx) {
        return prefs(ctx).getString(KEY_FIRST_NAME, "");
    }

    public static String getLastName(Context ctx) {
        return prefs(ctx).getString(KEY_LAST_NAME, "");
    }

    public static String getGender(Context ctx) {
        return prefs(ctx).getString(KEY_GENDER, "Male");
    }

    public static int getAge(Context ctx) {
        return prefs(ctx).getInt(KEY_AGE, 0);
    }

    public static float getHeightCm(Context ctx) {
        return prefs(ctx).getFloat(KEY_HEIGHT_CM, 0f);
    }

    public static float getWeightKg(Context ctx) {
        return prefs(ctx).getFloat(KEY_WEIGHT_KG, 0f);
    }

    public static String getPhone(Context ctx) {
        return prefs(ctx).getString(KEY_PHONE, "");
    }

    public static float calculateBmi(float heightCm, float weightKg) {
        if (heightCm <= 0f || weightKg <= 0f) return 0f;
        float hM = heightCm / 100f;
        return weightKg / (hM * hM);
    }

    public static String getBmiCategory(float bmi) {
        if (bmi <= 0f) return "Not set";
        if (bmi < 18.5f) return "Underweight";
        if (bmi < 25.0f) return "Healthy";
        if (bmi < 30.0f) return "Overweight";
        return "Obese";
    }

    public static boolean isMealDone(Context ctx, String planKey, int day, int mealIndex) {
        return prefs(ctx).getBoolean("meal_" + planKey + "_" + day + "_" + mealIndex, false);
    }

    public static void setMealDone(Context ctx, String planKey, int day, int mealIndex, boolean done) {
        prefs(ctx).edit()
                .putBoolean("meal_" + planKey + "_" + day + "_" + mealIndex, done)
                .apply();
    }

    public static int getCompletedMealsCount(Context ctx, String planKey, int day) {
        int count = 0;
        for (int i = 0; i < 4; i++) {
            if (isMealDone(ctx, planKey, day, i)) count++;
        }
        return count;
    }

    public static int getCompletedDaysCount(Context ctx, String planKey) {
        int doneDays = 0;
        for (int d = 1; d <= 7; d++) {
            if (getCompletedMealsCount(ctx, planKey, d) == 4) {
                doneDays++;
            }
        }
        return doneDays;
    }

    public static int getWaterCount(Context ctx, String planKey, int day) {
        return prefs(ctx).getInt("water_" + planKey + "_" + day, 0);
    }

    public static void setWaterCount(Context ctx, String planKey, int day, int glasses) {
        int clamped = Math.max(0, Math.min(8, glasses));
        prefs(ctx).edit()
                .putInt("water_" + planKey + "_" + day, clamped)
                .apply();
    }
}
