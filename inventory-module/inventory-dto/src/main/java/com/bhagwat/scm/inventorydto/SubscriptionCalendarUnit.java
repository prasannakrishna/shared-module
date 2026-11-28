package com.bhagwat.scm.inventorydto;

public enum SubscriptionCalendarUnit {
    DAY("D", "Day"),
    WEEK("W", "Week"),
    MONTH("M", "Month"),
    QUARTER("Q", "Quarter"),
    BIWEEKLY("B", "BiWeekly"),
    HALF_YEARLY("H", "Half-Yearly"),
    YEAR("Y", "Year");

    private final String code;
    private final String label;

    SubscriptionCalendarUnit(String code, String label) {
        this.code = code;
        this.label = label;
    }

    public String getCode() { return code; }
    public String getLabel() { return label; }
}