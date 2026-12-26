package com.adspace.dietplanapp;

public final class DietPlanData {

    public static final String PLAN_GAIN = "gain";
    public static final String PLAN_LOSS = "loss";

    public static class Meal {
        public final String title;
        public final String time;
        public final int calories;
        public final String[] items;

        public Meal(String title, String time, int calories, String... items) {
            this.title = title;
            this.time = time;
            this.calories = calories;
            this.items = items;
        }
    }

    public static class DayPlan {
        public final int day;
        public final String theme;
        public final int totalCalories;
        public final int proteinG;
        public final int carbsG;
        public final int fatG;
        public final Meal breakfast;
        public final Meal lunch;
        public final Meal snack;
        public final Meal dinner;
        public final String tip;

        public DayPlan(int day, String theme, int totalCalories, int proteinG, int carbsG, int fatG,
                       Meal breakfast, Meal lunch, Meal snack, Meal dinner, String tip) {
            this.day = day;
            this.theme = theme;
            this.totalCalories = totalCalories;
            this.proteinG = proteinG;
            this.carbsG = carbsG;
            this.fatG = fatG;
            this.breakfast = breakfast;
            this.lunch = lunch;
            this.snack = snack;
            this.dinner = dinner;
            this.tip = tip;
        }

        public Meal getMeal(int index) {
            switch (index) {
                case 0: return breakfast;
                case 1: return lunch;
                case 2: return snack;
                default: return dinner;
            }
        }
    }

    private DietPlanData() {}

    public static DayPlan getPlan(String planKey, int day) {
        int d = Math.max(1, Math.min(7, day));
        if (PLAN_LOSS.equals(planKey)) {
            return WEIGHT_LOSS[d - 1];
        }
        return WEIGHT_GAIN[d - 1];
    }

    public static Class<?> getDayActivityClass(String planKey, int day) {
        int d = Math.max(1, Math.min(7, day));
        if (PLAN_LOSS.equals(planKey)) {
            switch (d) {
                case 1: return DAYY1.class;
                case 2: return DAYY2.class;
                case 3: return DAYY3.class;
                case 4: return DAYY4.class;
                case 5: return DAYY5.class;
                case 6: return DAYY6.class;
                default: return DAYY7.class;
            }
        } else {
            switch (d) {
                case 1: return DAY1.class;
                case 2: return DAY2.class;
                case 3: return DAY3.class;
                case 4: return DAY4.class;
                case 5: return DAY5.class;
                case 6: return DAY6.class;
                default: return DAY7.class;
            }
        }
    }

    // Weight Gain 7-day plan (preserving original app's Indian meals + enriched macros, snacks & tips)
    private static final DayPlan[] WEIGHT_GAIN = new DayPlan[]{
            new DayPlan(
                    1, "High-Energy Start", 2550, 92, 340, 82,
                    new Meal("Breakfast", "8:00 AM", 540, "3 Boiled Potatoes with light salt", "1 Glass Full-Cream Milk", "Handful of soaked almonds"),
                    new Meal("Lunch", "1:30 PM", 780, "4 Whole-Wheat Chapati", "1 Bowl Steamed Rice", "Dal Tadka & Seasonal Sabji"),
                    new Meal("Evening Snack", "5:00 PM", 380, "1 Large Banana", "2 tbsp Peanut Butter on toast"),
                    new Meal("Dinner", "8:30 PM", 850, "1 Banana", "1 Boiled Egg (or Paneer)", "3 Chapati with light ghee"),
                    "Pair complex carbs with healthy fats like almonds or peanut butter for steady calorie surplus."
            ),
            new DayPlan(
                    2, "Strength & Dairy", 2680, 108, 335, 92,
                    new Meal("Breakfast", "8:00 AM", 620, "1 Glass Full-Cream Milk", "4 Ripe Bananas (or shake)"),
                    new Meal("Lunch", "1:30 PM", 860, "4 Whole-Wheat Chapati", "Paneer Bhurji (120g)", "1 Bowl Curd / Raita"),
                    new Meal("Evening Snack", "5:00 PM", 420, "Roasted Peanuts & Chana", "1 Glass Mango or Sweet Lassi"),
                    new Meal("Dinner", "8:30 PM", 780, "3 Whole-Wheat Chapati", "1 Bowl Green Vegetable Salad", "Light Dal Fry"),
                    "Paneer before/after midday activity gives slow-digesting casein protein to support recovery."
            ),
            new DayPlan(
                    3, "Lean Protein Focus", 2620, 118, 315, 84,
                    new Meal("Breakfast", "8:00 AM", 490, "2 Fresh Apples", "2 Boiled Eggs", "1 Slice Brown Bread"),
                    new Meal("Lunch", "1:30 PM", 760, "1 Bowl Steamed Rice", "1 Bowl Fruit-Mix Salad", "1 Bowl Rajma or Dal"),
                    new Meal("Evening Snack", "5:00 PM", 450, "Peanut-Banana Smoothie", "4–5 Dates & Walnuts"),
                    new Meal("Dinner", "8:30 PM", 920, "4 Whole-Wheat Chapati", "Grilled / Curry Chicken (100g)", "Cucumber & onion salad"),
                    "Add 1 teaspoon of ghee over warm chapatis or rice for effortless clean calories."
            ),
            new DayPlan(
                    4, "Balanced Bulk", 2590, 106, 325, 86,
                    new Meal("Breakfast", "8:00 AM", 520, "1 Bowl Poha with peanuts", "2 Boiled Eggs (or Sprouts)"),
                    new Meal("Lunch", "1:30 PM", 880, "4 Whole-Wheat Chapati", "Egg Bhurji (200g)", "1 Bowl Buttermilk"),
                    new Meal("Evening Snack", "5:00 PM", 410, "Sweet Potato Chaat", "1 Glass Warm Milk"),
                    new Meal("Dinner", "8:30 PM", 780, "1 Bowl Steamed Rice", "1 Large Bowl Masoor Dal", "Stir-fried veggies"),
                    "Eat consistently every 3–4 hours rather than skipping midday meals."
            ),
            new DayPlan(
                    5, "Plant Power Day", 2540, 96, 350, 78,
                    new Meal("Breakfast", "8:00 AM", 510, "1 Bowl Soaked Moth Dal (Sprouts)", "1 Banana & 5 Almonds"),
                    new Meal("Lunch", "1:30 PM", 860, "4 Whole-Wheat Chapati", "1 Bowl Rajma Sabji", "1 Bowl Jeera Rice"),
                    new Meal("Evening Snack", "5:00 PM", 420, "Dry-Fruit Trail Mix", "1 Cup Whole Milk Chai / Milk"),
                    new Meal("Dinner", "8:30 PM", 750, "3 Whole-Wheat Chapati", "1 Bowl Fresh Green Salad", "1 Bowl Mix Veg Curry"),
                    "Sprouted moth dal boosts bioavailability of B-vitamins and plant protein."
            ),
            new DayPlan(
                    6, "Power Recovery", 2640, 122, 305, 88,
                    new Meal("Breakfast", "8:00 AM", 530, "1 Bowl Soaked Black Chana", "2 Eggs or 50g Paneer"),
                    new Meal("Lunch", "1:30 PM", 890, "1 Large Bowl Rice", "Chicken Curry (100g)", "1 Bowl Green Salad"),
                    new Meal("Evening Snack", "5:00 PM", 440, "Banana Oats Milkshake", "1 tbsp Flax/Chia seeds"),
                    new Meal("Dinner", "8:30 PM", 780, "Boiled Chicken / Meat (100g)", "2 Chapati with light soup"),
                    "Focus on protein-rich meals after workouts to rebuild muscle tissue efficiently."
            ),
            new DayPlan(
                    7, "Recharge & Consolidate", 2580, 94, 342, 82,
                    new Meal("Breakfast", "8:00 AM", 550, "3 Boiled Potatoes", "1 Glass Full-Cream Milk", "5 Soaked Almonds"),
                    new Meal("Lunch", "1:30 PM", 810, "4 Whole-Wheat Chapati", "1 Bowl Steamed Rice", "Dal & Seasonal Sabji"),
                    new Meal("Evening Snack", "5:00 PM", 390, "Fruit Bowl with Honey", "Handful of Cashews"),
                    new Meal("Dinner", "8:30 PM", 830, "1 Banana", "1 Boiled Egg (or Paneer)", "3 Chapati with light ghee"),
                    "Track your weekly weight every morning before breakfast to adjust portion sizes next week."
            )
    };

    // Weight Loss 7-day plan (previously empty placeholder layouts — now fully populated!)
    private static final DayPlan[] WEIGHT_LOSS = new DayPlan[]{
            new DayPlan(
                    1, "Fresh Detox Reset", 1420, 72, 165, 42,
                    new Meal("Breakfast", "8:00 AM", 310, "1 Bowl Vegetable Oats", "1 Green Tea (no sugar)", "1 Boiled Egg White / 5 Almonds"),
                    new Meal("Lunch", "1:30 PM", 450, "2 Multigrain Chapati", "1 Bowl Yellow Moong Dal", "Cucumber, Tomato & Carrot Salad"),
                    new Meal("Evening Snack", "5:00 PM", 210, "1 Medium Apple", "1 Cup Roasted Makhana"),
                    new Meal("Dinner", "8:00 PM", 450, "1 Bowl Grilled Paneer / Tofu (80g)", "Steamed Broccoli & Beans", "Clear Vegetable Soup"),
                    "Start your morning with warm lemon water to kickstart hydration and curb cravings."
            ),
            new DayPlan(
                    2, "Fiber & Crunch", 1390, 68, 160, 40,
                    new Meal("Breakfast", "8:00 AM", 300, "2 Besan Chilla with mint chutney", "1 Cup Black Coffee / Green Tea"),
                    new Meal("Lunch", "1:30 PM", 440, "1 Bowl Brown Rice", "1 Bowl Spinach Dal (Palak)", "1 Small Bowl Low-Fat Curd"),
                    new Meal("Evening Snack", "5:00 PM", 200, "1 Guava or Pear", "10 Roasted Chana"),
                    new Meal("Dinner", "8:00 PM", 450, "2 Jowar / Bajra Roti", "Mixed Vegetable Stir-Fry", "Light Tomato Soup"),
                    "Eating a salad bowl 10 minutes before lunch naturally reduces overall calorie intake."
            ),
            new DayPlan(
                    3, "High-Protein Lean", 1450, 86, 148, 44,
                    new Meal("Breakfast", "8:00 AM", 320, "2 Boiled Eggs (or Sprouts Chaat)", "1 Slice Whole-Wheat Toast", "Green Tea"),
                    new Meal("Lunch", "1:30 PM", 460, "2 Whole-Wheat Chapati", "100g Grilled Chicken / Soya Chunks", "1 Bowl Green Salad"),
                    new Meal("Evening Snack", "5:00 PM", 220, "1 Glass Spiced Buttermilk", "Handful of Almonds & Walnuts"),
                    new Meal("Dinner", "8:00 PM", 450, "1 Bowl Moong Dal Khichdi (light)", "Steamed veggies on the side"),
                    "Prioritize protein at every meal to keep you full longer and preserve lean muscle."
            ),
            new DayPlan(
                    4, "Light & Clean", 1380, 66, 162, 38,
                    new Meal("Breakfast", "8:00 AM", 290, "1 Bowl Poha with lots of veggies", "1/2 Grapefruit or Orange"),
                    new Meal("Lunch", "1:30 PM", 440, "2 Multigrain Chapati", "1 Bowl Lauki / Bottle Gourd Sabji", "1 Bowl Curd & Cucumber"),
                    new Meal("Evening Snack", "5:00 PM", 200, "1 Cup Green Tea", "1 Bowl Papaya Cubes"),
                    new Meal("Dinner", "8:00 PM", 450, "1 Bowl Quinoa / Dalia Upma", "Sautéed Bell Peppers & Paneer (50g)"),
                    "Try finishing dinner at least 2.5 hours before sleep for better digestion."
            ),
            new DayPlan(
                    5, "Metabolism Boost", 1440, 80, 152, 42,
                    new Meal("Breakfast", "8:00 AM", 310, "1 Bowl Sprouted Moong Salad", "Lemon, tomato & coriander", "1 Cup Warm Water / Tea"),
                    new Meal("Lunch", "1:30 PM", 460, "1 Bowl Rajma (light oil)", "1 Small Bowl Steamed Rice", "Kachumber Salad"),
                    new Meal("Evening Snack", "5:00 PM", 210, "1 Boiled Corn Cup (no butter)", "1 Cup Herbal Tea"),
                    new Meal("Dinner", "8:00 PM", 460, "100g Grilled Fish / Tofu", "Large Bowl Stir-Fried Greens", "Clear Dal Soup"),
                    "Swap sugary drinks for infused water with mint, cucumber, or lemon."
            ),
            new DayPlan(
                    6, "Smart Balance", 1410, 74, 158, 41,
                    new Meal("Breakfast", "8:00 AM", 300, "2 Moong Dal Chilla", "Mint-coriander chutney"),
                    new Meal("Lunch", "1:30 PM", 450, "2 Whole-Wheat Chapati", "1 Bowl Chana Masala (light)", "Fresh Onion & Cucumber Salad"),
                    new Meal("Evening Snack", "5:00 PM", 210, "1 Glass Unsweetened Chaas", "1 Cup Roasted Puffed Rice"),
                    new Meal("Dinner", "8:00 PM", 450, "1 Bowl Warm Vegetable Soup", "Paneer Tikka (75g, dry-roasted)"),
                    "Chew slowly and avoid screens while eating to recognize fullness signals earlier."
            ),
            new DayPlan(
                    7, "Mindful Reset", 1430, 76, 160, 42,
                    new Meal("Breakfast", "8:00 AM", 310, "1 Bowl Oats & Chia Porridge", "Topped with 1/2 Apple & Cinnamon"),
                    new Meal("Lunch", "1:30 PM", 460, "2 Multigrain Chapati", "1 Bowl Mix Dal", "Large Bowl Green Salad"),
                    new Meal("Evening Snack", "5:00 PM", 210, "Seasonal Fruit Bowl", "5 Soaked Almonds"),
                    new Meal("Dinner", "8:00 PM", 450, "Light Khichdi or Veg Dalia", "Steamed Veggies & 1 Cup Curd"),
                    "Pair this meal plan with a brisk 30-minute walk daily for sustainable results."
            )
    };
}
