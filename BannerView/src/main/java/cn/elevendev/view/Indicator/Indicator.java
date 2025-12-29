package cn.elevendev.view.Indicator;

import android.view.View;

import androidx.annotation.NonNull;

import cn.elevendev.view.Config.IndicatorConfig;
import cn.elevendev.view.Listener.OnPageChangeListener;

public interface Indicator extends OnPageChangeListener {
    @NonNull
    View getIndicatorView();

    IndicatorConfig getIndicatorConfig();

    void onPageChanged(int count, int currentPosition);

}
