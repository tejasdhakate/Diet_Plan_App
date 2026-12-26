package com.adspace.dietplanapp;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.Locale;

public final class PlanDaysHelper {

    private PlanDaysHelper() {}

    public static void render(AppCompatActivity activity, String planKey) {
        boolean isLoss = DietPlanData.PLAN_LOSS.equals(planKey);
        int accentColor = ContextCompat.getColor(activity, isLoss ? R.color.accent_loss : R.color.accent_gain);
        int accentBg = ContextCompat.getColor(activity, isLoss ? R.color.accent_loss_container : R.color.accent_gain_container);

        View btnBack = activity.findViewById(R.id.btn_back_plan);
        btnBack.setOnClickListener(v -> activity.finish());

        TextView tvTitle = activity.findViewById(R.id.tv_plan_title);
        TextView tvSubtitle = activity.findViewById(R.id.tv_plan_subtitle);
        tvTitle.setText(isLoss ? R.string.weight_loss_in_7_days : R.string.weight_gain_in_7_days);
        tvSubtitle.setText(isLoss
                ? "Balanced calorie-deficit Indian meal schedule"
                : "High-energy calorie-surplus Indian meal schedule");

        int doneDays = UserPrefs.getCompletedDaysCount(activity, planKey);
        TextView tvProgressVal = activity.findViewById(R.id.tv_plan_progress_value);
        LinearProgressIndicator progressWeek = activity.findViewById(R.id.progress_plan_week);
        tvProgressVal.setText(doneDays + " / 7 days");
        tvProgressVal.setTextColor(accentColor);
        progressWeek.setIndicatorColor(accentColor);
        progressWeek.setProgress(doneDays, true);

        LinearLayout container = activity.findViewById(R.id.container_day_cards);
        container.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(activity);

        for (int day = 1; day <= 7; day++) {
            final int d = day;
            DietPlanData.DayPlan plan = DietPlanData.getPlan(planKey, d);
            int mealsDone = UserPrefs.getCompletedMealsCount(activity, planKey, d);
            boolean complete = (mealsDone == 4);

            View card = inflater.inflate(R.layout.item_day_card, container, false);
            LinearLayout badge = card.findViewById(R.id.badge_day);
            TextView tvDayNum = card.findViewById(R.id.tv_item_day_num);
            TextView tvTheme = card.findViewById(R.id.tv_item_day_theme);
            TextView tvMeta = card.findViewById(R.id.tv_item_day_meta);
            ImageView ivStatus = card.findViewById(R.id.iv_item_day_status);

            badge.getBackground().mutate().setTint(
                    complete ? ContextCompat.getColor(activity, R.color.status_success_bg) : accentBg);
            tvDayNum.setText(String.valueOf(d));
            tvDayNum.setTextColor(complete ? ContextCompat.getColor(activity, R.color.status_success) : accentColor);
            tvTheme.setText(plan.theme);
            tvMeta.setText(String.format(Locale.US, "%,d kcal · 4 meals · %d/4 done", plan.totalCalories, mealsDone));

            if (complete) {
                ivStatus.setImageResource(R.drawable.ic_check_circle);
            } else {
                ivStatus.setImageResource(R.drawable.ic_chevron_right);
            }

            card.setOnClickListener(v ->
                    activity.startActivity(new Intent(activity, DietPlanData.getDayActivityClass(planKey, d))));

            container.addView(card);
        }
    }
}
