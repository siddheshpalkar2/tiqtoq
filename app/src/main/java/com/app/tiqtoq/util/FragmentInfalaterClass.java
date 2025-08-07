package com.app.tiqtoq.util;

import android.app.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;


public class FragmentInfalaterClass<T extends Fragment> {


    private static FragmentInfalaterClass singleton = new FragmentInfalaterClass();

    /* A private Constructor prevents any other
     * class from instantiating.
     */
    private FragmentInfalaterClass() {
    }

    /* Static 'instance' method */
    public static FragmentInfalaterClass getInstance() {
        return singleton;
    }


/*    public void inflate(T fragment, Activity activity, int resId) {
        FragmentTransaction transaction = activity.getFragmentManager()
                .beginTransaction();

        transaction.replace(resId, fragment)
                .addToBackStack(null).commit();
    }*/


    public void inflateWithBackstack(T fragment, AppCompatActivity activity, int resId) {
        FragmentTransaction transaction = activity.getSupportFragmentManager()
                .beginTransaction();
        // transaction.setCustomAnimations(R.anim.enter_right, 0);
        transaction.replace(resId, fragment).addToBackStack(null)
                .commit();

    }


    public void inflateWithoutBackstack(T fragment, AppCompatActivity activity, int resId) {
        FragmentTransaction transaction = activity.getSupportFragmentManager()
                .beginTransaction();
        //  transaction.setCustomAnimations(R.anim.enter_right, 0);
        transaction.replace(resId, fragment)
                .commit();

    }


    public void inflateWithoutBackstackTs(android.app.Fragment fragment, Activity activity, int resId) {
        android.app.FragmentTransaction transaction = activity.getFragmentManager()
                .beginTransaction();
        // transaction.setCustomAnimations(R.anim.enter_right, 0);
        transaction.replace(resId, fragment)
                .commit();

    }

/*    public void inflateWithoutBacstack(T fragment, Activity activity, int resId) {
        FragmentTransaction transaction = activity.getFragmentManager()
                .beginTransaction();
        transaction.replace(resId, fragment)
                .commit();

    }*/
}