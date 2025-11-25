package com.slzhibo.library.utils.immersionbar;

/* loaded from: classes12.dex */
public class BarProperties {
    private int actionBarHeight;
    private boolean hasNavigationBar;
    private boolean landscapeLeft;
    private boolean landscapeRight;
    private int navigationBarHeight;
    private int navigationBarWidth;
    private int notchHeight;
    private boolean notchScreen;
    private boolean portrait;
    private int statusBarHeight;

    public boolean isPortrait() {
        return this.portrait;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setPortrait(boolean z) {
        this.portrait = z;
    }

    public boolean isLandscapeLeft() {
        return this.landscapeLeft;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setLandscapeLeft(boolean z) {
        this.landscapeLeft = z;
    }

    public boolean isLandscapeRight() {
        return this.landscapeRight;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setLandscapeRight(boolean z) {
        this.landscapeRight = z;
    }

    public boolean isNotchScreen() {
        return this.notchScreen;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNotchScreen(boolean z) {
        this.notchScreen = z;
    }

    public boolean hasNavigationBar() {
        return this.hasNavigationBar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNavigationBar(boolean z) {
        this.hasNavigationBar = z;
    }

    public int getStatusBarHeight() {
        return this.statusBarHeight;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setStatusBarHeight(int i) {
        this.statusBarHeight = i;
    }

    public int getNavigationBarHeight() {
        return this.navigationBarHeight;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNavigationBarHeight(int i) {
        this.navigationBarHeight = i;
    }

    public int getNavigationBarWidth() {
        return this.navigationBarWidth;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNavigationBarWidth(int i) {
        this.navigationBarWidth = i;
    }

    public int getNotchHeight() {
        return this.notchHeight;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNotchHeight(int i) {
        this.notchHeight = i;
    }

    public int getActionBarHeight() {
        return this.actionBarHeight;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setActionBarHeight(int i) {
        this.actionBarHeight = i;
    }
}
