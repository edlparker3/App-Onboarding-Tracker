package com.example.onboarding;

import com.example.onboarding.ui.FxUiController;
import javafx.application.Application;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

public class OnboardingTrackerFxApplication extends Application {

    private ConfigurableApplicationContext context;

    @Override
    public void init() {
        context = new SpringApplicationBuilder(AppOnboardingTrackerApplication.class).run();
    }

    @Override
    public void start(Stage primaryStage) {
        FxUiController controller = context.getBean(FxUiController.class);
        controller.start(primaryStage);
    }

    @Override
    public void stop() {
        if (context != null) {
            context.close();
        }
    }
}
