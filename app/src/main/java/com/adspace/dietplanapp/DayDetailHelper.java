package com.adspace.dietplanapp;

import android.content.Intent;
import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.progressindicator.LinearProgressIndicator;

public final class DayDetailHelper {

    private DayDetailHelper() {}

    public static void bind(AppCompatActivity activity, String planKey, int day) {
        activity.setContentView(R.layout.activity_day_detail);
        DietPlanData.DayPlan plan = DietPlanData.getPlan(planKey, day);
        boolean isLoss = DietPlanData.PLAN_LOSS.equals(planKey);

        int accentColor = ContextCompat.getColor(activity, isLoss ? R.color.accent_loss : R.color.accent_gain);
        int accentBg = ContextCompat.getColor(activity, isLoss ? R.color.accent_loss_container : R.color.accent_gain_container);

        // Top Bar
        View btnBack = activity.findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> activity.finish());

        TextView tvTitle = activity.findViewById(R.id.tv_day_title);
        TextView tvSubtitle = activity.findViewById(R.id.tv_day_subtitle);
        TextView tvBadge = activity.findViewById(R.id.tv_plan_badge);
        tvTitle.setText("Day " + plan.day);
        tvSubtitle.setText(plan.theme);
        tvBadge.setText(isLoss ? "WEIGHT LOSS" : "WEIGHT GAIN");
        tvBadge.setTextColor(accentColor);
        tvBadge.getBackground().mutate().setTint(accentBg);

        // Summary Hero Card
        TextView tvCalories = activity.findViewById(R.id.tv_total_calories);
        TextView tvProtein = activity.findViewById(R.id.tv_protein);
        TextView tvCarbs = activity.findViewById(R.id.tv_carbs);
        TextView tvFat = activity.findViewById(R.id.tv_fat);
        TextView tvMealProgress = activity.findViewById(R.id.tv_meal_progress);
        LinearProgressIndicator progressBar = activity.findViewById(R.id.progress_meals);
        progressBar.setIndicatorColor(accentColor);

        tvCalories.setText(String.valueOf(plan.totalCalories));
        tvProtein.setText(plan.proteinG + "g");
        tvCarbs.setText(plan.carbsG + "g");
        tvFat.setText(plan.fatG + "g");

        Runnable updateProgress = () -> {
            int done = UserPrefs.getCompletedMealsCount(activity, planKey, day);
            tvMealProgress.setText(done + " of 4 meals completed");
            progressBar.setProgress(done * 25, true);
        };
        updateProgress.run();

        // Hydration Tracker (8 interactive glasses)
        setupWaterTracker(activity, planKey, day);

        // Meal Cards
        bindMealCard(activity, planKey, day, 0, plan.breakfast, R.id.card_meal_0, R.id.iv_meal_0,
                R.id.tv_meal_title_0, R.id.tv_meal_time_0, R.id.tv_meal_kcal_0, R.id.tv_meal_items_0,
                R.id.cb_meal_0, R.drawable.ic_meal_breakfast, R.color.meal_breakfast_bg, updateProgress);

        bindMealCard(activity, planKey, day, 1, plan.lunch, R.id.card_meal_1, R.id.iv_meal_1,
                R.id.tv_meal_title_1, R.id.tv_meal_time_1, R.id.tv_meal_kcal_1, R.id.tv_meal_items_1,
                R.id.cb_meal_1, R.drawable.ic_meal_lunch, R.color.meal_lunch_bg, updateProgress);

        bindMealCard(activity, planKey, day, 2, plan.snack, R.id.card_meal_2, R.id.iv_meal_2,
                R.id.tv_meal_title_2, R.id.tv_meal_time_2, R.id.tv_meal_kcal_2, R.id.tv_meal_items_2,
                R.id.cb_meal_2, R.drawable.ic_meal_snack, R.color.meal_snack_bg, updateProgress);

        bindMealCard(activity, planKey, day, 3, plan.dinner, R.id.card_meal_3, R.id.iv_meal_3,
                R.id.tv_meal_title_3, R.id.tv_meal_time_3, R.id.tv_meal_kcal_3, R.id.tv_meal_items_3,
                R.id.cb_meal_3, R.drawable.ic_meal_dinner, R.color.meal_dinner_bg, updateProgress);

        // Tip
        TextView tvTip = activity.findViewById(R.id.tv_daily_tip);
        tvTip.setText(plan.tip);

        // Prev / Next Day Navigation
        View btnPrev = activity.findViewById(R.id.btn_prev_day);
        View btnNext = activity.findViewById(R.id.btn_next_day);
        TextView tvPrev = activity.findViewById(R.id.tv_prev_day);
        TextView tvNext = activity.findViewById(R.id.tv_next_day);

        if (day <= 1) {
            btnPrev.setAlpha(0.35f);
            btnPrev.setEnabled(false);
            tvPrev.setText("First Day");
        } else {
            tvPrev.setText("Day " + (day - 1));
            btnPrev.setOnClickListener(v -> {
                activity.startActivity(new Intent(activity, DietPlanData.getDayActivityClass(planKey, day - 1)));
                activity.finish();
            });
        }

        if (day >= 7) {
            btnNext.setAlpha(0.35f);
            btnNext.setEnabled(false);
            tvNext.setText("Last Day");
        } else {
            tvNext.setText("Day " + (day + 1));
            btnNext.setOnClickListener(v -> {
                activity.startActivity(new Intent(activity, DietPlanData.getDayActivityClass(planKey, day + 1)));
                activity.finish();
            });
        }
    }

    private static void setupWaterTracker(AppCompatActivity activity, String planKey, int day) {
        TextView tvWaterCount = activity.findViewById(R.id.tv_water_count);
        LinearLayout container = activity.findViewById(R.id.layout_water_glasses);
        int[] current = {UserPrefs.getWaterCount(activity, planKey, day)};

        Runnable render = () -> {
            tvWaterCount.setText(current[0] + " / 8 glasses");
            for (int i = 0; i < container.getChildCount(); i++) {
                View glass = container.getChildAt(i);
                glass.setBackgroundResource(i < current[0]
                        ? R.drawable.bg_water_glass_on
                        : R.drawable.bg_water_glass_off);
            }
        };

        for (int i = 0; i < container.getChildCount(); i++) {
            final int glassIndex = i + 1;
            container.getChildAt(i).setOnClickListener(v -> {
                current[0] = (current[0] == glassIndex) ? glassIndex - 1 : glassIndex;
                UserPrefs.setWaterCount(activity, planKey, day, current[0]);
                render.run();
            });
        }
        render.run();
    }

    private static void bindMealCard(
            AppCompatActivity activity, String planKey, int day, int mealIndex,
            DietPlanData.Meal meal, int cardId, int iconId, int titleId, int timeId,
            int kcalId, int itemsId, int checkId, int iconRes, int iconBgColorRes,
            Runnable onProgressChange
    ) {
        MaterialCardView card = activity.findViewById(cardId);
        ImageView ivIcon = activity.findViewById(iconId);
        TextView tvTitle = activity.findViewById(titleId);
        TextView tvTime = activity.findViewById(timeId);
        TextView tvKcal = activity.findViewById(kcalId);
        TextView tvItems = activity.findViewById(itemsId);
        MaterialCheckBox cbDone = activity.findViewById(checkId);

        ivIcon.setImageResource(iconRes);
        ivIcon.getBackground().mutate().setTint(ContextCompat.getColor(activity, iconBgColorRes));
        tvTitle.setText(meal.title);
        tvTime.setText(meal.time);
        tvKcal.setText(meal.calories + " kcal");

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < meal.items.length; i++) {
            if (i > 0) sb.append('\n');
            sb.append("•  ").append(meal.items[i]);
        }
        tvItems.setText(sb.toString());

        boolean done = UserPrefs.isMealDone(activity, planKey, day, mealIndex);
        cbDone.setChecked(done);
        applyDoneStyle(activity, card, tvTitle, done);

        cbDone.setOnCheckedChangeListener((buttonView, isChecked) -> {
            UserPrefs.setMealDone(activity, planKey, day, mealIndex, isChecked);
            applyDoneStyle(activity, card, tvTitle, isChecked);
            onProgressChange.run();
        });

        card.setOnClickListener(v -> cbDone.setChecked(!cbDone.isChecked()));
    }

    private static void applyDoneStyle(AppCompatActivity activity, MaterialCardView card, TextView tvTitle, boolean done) {
        if (done) {
            tvTitle.setPaintFlags(tvTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            tvTitle.setAlpha(0.65f);
            card.setStrokeColor(ContextCompat.getColor(activity, R.color.primary));
        } else {
            tvTitle.setPaintFlags(tvTitle.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
            tvTitle.setAlpha(1.0f);
            card.setStrokeColor(ContextCompat.getColor(activity, R.color.stroke_subtle));
        }
    }
}
