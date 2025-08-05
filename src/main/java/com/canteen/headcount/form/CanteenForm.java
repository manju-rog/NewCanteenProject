package com.canteen.headcount.form;

public class CanteenForm {
    private String canteenCode;
    private String date;
    private String lastUpdatedTime;
    private int totalHeadcount;

    // Baine Marie Count
    private int baineMarie11;
    private int baineMarie12;
    private int baineMarie21;
    private int baineMarie22;
    private int baineMarie31;
    private int baineMarie32;
    private int baineMarie41;
    private int baineMarie42;

    // Shift Meal Count
    private int firstShiftBreakfast;
    private int firstShiftLunch1;
    private int firstShiftLunch2;

    private int generalShiftBreakfast;
    private int generalShiftLunch1;
    private int generalShiftLunch2;

    private int secondShiftSnacks;
    private int secondShiftDinner1;
    private int secondShiftDinner2;

    private int nightShiftSnacks;

    // Getters and Setters

    public String getCanteenCode() {
        return canteenCode;
    }

    public void setCanteenCode(String canteenCode) {
        this.canteenCode = canteenCode;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getLastUpdatedTime() {
        return lastUpdatedTime;
    }

    public void setLastUpdatedTime(String lastUpdatedTime) {
        this.lastUpdatedTime = lastUpdatedTime;
    }

    public int getTotalHeadcount() {
        return totalHeadcount;
    }

    public void setTotalHeadcount(int totalHeadcount) {
        this.totalHeadcount = totalHeadcount;
    }

    public int getBaineMarie11() {
        return baineMarie11;
    }

    public void setBaineMarie11(int baineMarie11) {
        this.baineMarie11 = baineMarie11;
    }

    public int getBaineMarie12() {
        return baineMarie12;
    }

    public void setBaineMarie12(int baineMarie12) {
        this.baineMarie12 = baineMarie12;
    }

    public int getBaineMarie21() {
        return baineMarie21;
    }

    public void setBaineMarie21(int baineMarie21) {
        this.baineMarie21 = baineMarie21;
    }

    public int getBaineMarie22() {
        return baineMarie22;
    }

    public void setBaineMarie22(int baineMarie22) {
        this.baineMarie22 = baineMarie22;
    }

    public int getBaineMarie31() {
        return baineMarie31;
    }

    public void setBaineMarie31(int baineMarie31) {
        this.baineMarie31 = baineMarie31;
    }

    public int getBaineMarie32() {
        return baineMarie32;
    }

    public void setBaineMarie32(int baineMarie32) {
        this.baineMarie32 = baineMarie32;
    }

    public int getBaineMarie41() {
        return baineMarie41;
    }

    public void setBaineMarie41(int baineMarie41) {
        this.baineMarie41 = baineMarie41;
    }

    public int getBaineMarie42() {
        return baineMarie42;
    }

    public void setBaineMarie42(int baineMarie42) {
        this.baineMarie42 = baineMarie42;
    }

    public int getFirstShiftBreakfast() {
        return firstShiftBreakfast;
    }

    public void setFirstShiftBreakfast(int firstShiftBreakfast) {
        this.firstShiftBreakfast = firstShiftBreakfast;
    }

    public int getFirstShiftLunch1() {
        return firstShiftLunch1;
    }

    public void setFirstShiftLunch1(int firstShiftLunch1) {
        this.firstShiftLunch1 = firstShiftLunch1;
    }

    public int getFirstShiftLunch2() {
        return firstShiftLunch2;
    }

    public void setFirstShiftLunch2(int firstShiftLunch2) {
        this.firstShiftLunch2 = firstShiftLunch2;
    }

    public int getGeneralShiftBreakfast() {
        return generalShiftBreakfast;
    }

    public void setGeneralShiftBreakfast(int generalShiftBreakfast) {
        this.generalShiftBreakfast = generalShiftBreakfast;
    }

    public int getGeneralShiftLunch1() {
        return generalShiftLunch1;
    }

    public void setGeneralShiftLunch1(int generalShiftLunch1) {
        this.generalShiftLunch1 = generalShiftLunch1;
    }

    public int getGeneralShiftLunch2() {
        return generalShiftLunch2;
    }

    public void setGeneralShiftLunch2(int generalShiftLunch2) {
        this.generalShiftLunch2 = generalShiftLunch2;
    }

    public int getSecondShiftSnacks() {
        return secondShiftSnacks;
    }

    public void setSecondShiftSnacks(int secondShiftSnacks) {
        this.secondShiftSnacks = secondShiftSnacks;
    }

    public int getSecondShiftDinner1() {
        return secondShiftDinner1;
    }

    public void setSecondShiftDinner1(int secondShiftDinner1) {
        this.secondShiftDinner1 = secondShiftDinner1;
    }

    public int getSecondShiftDinner2() {
        return secondShiftDinner2;
    }

    public void setSecondShiftDinner2(int secondShiftDinner2) {
        this.secondShiftDinner2 = secondShiftDinner2;
    }

    public int getNightShiftSnacks() {
        return nightShiftSnacks;
    }

    public void setNightShiftSnacks(int nightShiftSnacks) {
        this.nightShiftSnacks = nightShiftSnacks;
    }

    @Override
    public String toString() {
        return "CanteenForm{" +
                "canteenCode='" + canteenCode + '\'' +
                ", date='" + date + '\'' +
                ", lastUpdatedTime='" + lastUpdatedTime + '\'' +
                ", totalHeadcount=" + totalHeadcount +
                ", baineMarie11=" + baineMarie11 +
                ", baineMarie12=" + baineMarie12 +
                ", baineMarie21=" + baineMarie21 +
                ", baineMarie22=" + baineMarie22 +
                ", baineMarie31=" + baineMarie31 +
                ", baineMarie32=" + baineMarie32 +
                ", baineMarie41=" + baineMarie41 +
                ", baineMarie42=" + baineMarie42 +
                ", firstShiftBreakfast=" + firstShiftBreakfast +
                ", firstShiftLunch1=" + firstShiftLunch1 +
                ", firstShiftLunch2=" + firstShiftLunch2 +
                ", generalShiftBreakfast=" + generalShiftBreakfast +
                ", generalShiftLunch1=" + generalShiftLunch1 +
                ", generalShiftLunch2=" + generalShiftLunch2 +
                ", secondShiftSnacks=" + secondShiftSnacks +
                ", secondShiftDinner1=" + secondShiftDinner1 +
                ", secondShiftDinner2=" + secondShiftDinner2 +
                ", nightShiftSnacks=" + nightShiftSnacks +
                '}';
    }
}
