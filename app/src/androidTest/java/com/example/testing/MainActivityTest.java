package com.example.testing;



import androidx.test.espresso.Espresso;
import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.hamcrest.Matcher;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.matcher.RootMatchers.withDecorView;
import static androidx.test.espresso.matcher.ViewMatchers.hasErrorText;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;

import static org.hamcrest.Matchers.not;

import android.view.View;

import java.util.concurrent.TimeUnit;

@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule // for activity
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);


    @Test
    public void testFormSubmission() throws InterruptedException {
        onView(withId(R.id.usernameField)).perform(typeText("Sumeka"), closeSoftKeyboard());
        onView(withId(R.id.emailField)).perform(typeText("sumeka@gmail.com"), closeSoftKeyboard());
        // Click submit button
        onView(withId(R.id.submitButton)).perform(click());

        //waits in the page after navigation, for seconds
        Thread.sleep(4000);

        // check if fragment is launched by verify the output TextView
        onView(withId(R.id.outputText)).check(matches(isDisplayed()));


        //verify the passed data is displayed
        onView(withText("Username: Sumeka\nEmail: sumeka@gmail.com")).check(matches(isDisplayed()));

//        onView(withId(R.id.outputText)).check(ViewAssertions.matches(isDisplayed()));
        onView(withId(R.id.outputText)).check(matches(ViewMatchers.isDisplayed()));
        onView(withId(R.id.dummyButton)).perform(click());

    }

    @Test
    public void testUserNameField(){
        onView(withId(R.id.usernameField)).perform(typeText("name"));
        onView(withId(R.id.usernameField)).check(matches(ViewMatchers.isFocusable()));
    }

    @Test
    public void testInvalidUserName(){
        onView(withId(R.id.usernameField)).perform(typeText("S@! "), closeSoftKeyboard());
        onView(withId(R.id.submitButton)).perform(click());
        onView(withId(R.id.usernameField)).check(matches(hasErrorText("Username must be 3-15 letters with no spaces/symbols")));



    }

    @Test
    public void testInvalidEmail(){
        onView(withId(R.id.emailField)).perform(typeText("sumeka@gmail"), closeSoftKeyboard());
        onView(withId(R.id.submitButton)).perform(click());
        onView(withId(R.id.emailField)).check(matches(hasErrorText("Invalid email format")));
    }

    @Test
    public void afterFormSubmission() throws InterruptedException {

        onView(withId(R.id.usernameField)).perform(typeText("Sumeka"), closeSoftKeyboard());
        onView(withId(R.id.emailField)).perform(typeText("sumeka@gmail.com"), closeSoftKeyboard());
        onView(withId(R.id.submitButton)).perform(click());

        Thread.sleep(4000);

        Espresso.pressBack();
        onView(withId(R.id.usernameField)).check(matches(withText("")));
        onView(withId(R.id.emailField)).check(matches(withText("")));

    }



    @Test
    public void displayFragmentNavigatesToAnotherFragment() throws InterruptedException {

        onView(withId(R.id.usernameField)).perform(typeText("Sumeka"), closeSoftKeyboard());
        onView(withId(R.id.emailField)).perform(typeText("sumeka@gmail.com"), closeSoftKeyboard());

        onView(withId(R.id.submitButton)).perform(click());

        //waits in the page after navigation, for seconds
        Thread.sleep(4000);

        // check if fragment is launched by verify the output TextView
        onView(withId(R.id.outputText)).check(matches(isDisplayed()));


        //verify the passed data is displayed
        onView(withText("Username: Sumeka\nEmail: sumeka@gmail.com")).check(matches(isDisplayed()));

        onView(withId(R.id.dummyButton)).perform(click());
        onView(withId(R.id.navigateFromFragmentToFragment)).perform(click());

        Thread.sleep(4000);

        onView(withId(R.id.imageView)).check(matches(isDisplayed()));
        onView(withId(R.id.imageText)).check(matches((isDisplayed())));

        Thread.sleep(4000);


    }



}
