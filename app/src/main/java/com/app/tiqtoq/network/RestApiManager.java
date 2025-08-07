package com.app.tiqtoq.network;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

import com.app.tiqtoq.model.BaseApiData;
import com.app.tiqtoq.model.CategoryData;
import com.app.tiqtoq.model.CommentApiData;
import com.app.tiqtoq.model.FollowerUserData;
import com.app.tiqtoq.model.ForgetOtpData;
import com.app.tiqtoq.model.ForgetPasswordData;
import com.app.tiqtoq.model.LanguageApiData;
import com.app.tiqtoq.model.LoginData;
import com.app.tiqtoq.model.MediaSoundApiData;
import com.app.tiqtoq.model.MediaSoundVideoApiData;
import com.app.tiqtoq.model.OtpData;
import com.app.tiqtoq.model.ProfileData;
import com.app.tiqtoq.model.ProfileMediaData;
import com.app.tiqtoq.model.RegisterData;
import com.app.tiqtoq.model.ReportData;
import com.app.tiqtoq.model.SaveCategoryData;
import com.app.tiqtoq.model.SaveCommentData;
import com.app.tiqtoq.model.SaveLanguageData;
import com.app.tiqtoq.model.SoundApiData;
import com.app.tiqtoq.model.StateData;
import com.app.tiqtoq.model.VideoApiData;
import com.app.tiqtoq.util.Constants;
import com.app.tiqtoq.util.SharedPref;
import com.app.tiqtoq.util.UserInstance;

import java.util.HashMap;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class RestApiManager {

    public static String mAccessToken = "";

 /*   static String baseUrl = "https://vedopchar.in/newsAPI/index.php/PdfController/";

    static Retrofit retrofit = new Retrofit.Builder().baseUrl(baseUrl).addConverterFactory(GsonConverterFactory.create()).build();

    static ApiInterface apiInterface = retrofit.create(ApiInterface.class);


    public static void getArunData() {

        Call<ResponseBody> responseBodyCall = apiInterface.getArunData();

        responseBodyCall.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                try {



                    Log.e("Data","="+response.body().string());



                } catch (IOException e) {
                    e.printStackTrace();
                }

            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {

            }
        });

    }*/



/*    public static void getArticleListByCategory(String parameters,
                                                final Context context,
                                                final CommonInterfaces.ArticleListDelegate delegate) {


        Call<ResponseBody> responseBodyCall = ApiClient.getInstance().getApiService().getSpecificArticleCatList(parameters);

        responseBodyCall.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    String res = response.body().string();
                    JSONObject object = new JSONObject(res);
                    Log.e("getArtiByCategory", " " + res);
                    delegate.successCategoryWiseList(JSonParser.stringJSonToGetAllCategories(object.getJSONArray("posts").toString()));
                } catch (Exception e) {
                    e.printStackTrace();
                    //  delegate.signUpFailure("Login failed");
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                try {
                    //   delegate.signUpFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    //  delegate.signUpFailure("Login failed. Try again");
                }
            }
        });
    }*/


    public static void login(Map<String, String> parameters,
                             final Context context,
                             final CommonInterfaces.LoginDelegate delegate) {

        Call<LoginData> responseBodyCall = ApiClient.getInstance().getApiService().login(parameters);

        responseBodyCall.enqueue(new Callback<LoginData>() {
            @Override
            public void onResponse(Call<LoginData> call, Response<LoginData> response) {

                try {
                    Log.e("respoLogin", "==res" + response.raw());
                    LoginData loginData = response.body();
                    Log.e("respoLogin", "res==" + loginData);

                    if (response.isSuccessful() && null != loginData && loginData.statusCode == 200 && null != loginData.data && !TextUtils.isEmpty(loginData.data.accessToken)) {
                        mAccessToken = "Bearer " + loginData.data.accessToken;
                        SharedPref.getPrefsHelper().saveAuth(mAccessToken);
                        SharedPref.getPrefsHelper().saveIdName(loginData.data.tiqToqId);
                        SharedPref.getPrefsHelper().saveUserId(loginData.data.userId);
                        delegate.loginSuccess(loginData);
                    } else {
                        if (null != loginData) {
                            delegate.loginFailure(loginData.message);
                        }
                        delegate.loginFailure("Something went wrong !");
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.loginFailure("Login failed");
                }
            }

            @Override
            public void onFailure(Call<LoginData> call, Throwable t) {
                try {

                    //   Log.e("thor=","="+toString());
                    //    Log.e("thor=","="+call.execute().message().toString());

                    delegate.loginFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.loginFailure("Login failed. Try again");
                }
            }
        });
    }

    public static void registration(Map<String, String> parameters,
                                    final Context context,
                                    final CommonInterfaces.RegistrationDelegate delegate) {
        Call<RegisterData> responseBodyCall = ApiClient.getInstance().getApiService().registration(parameters);
        responseBodyCall.enqueue(new Callback<RegisterData>() {
            @Override
            public void onResponse(Call<RegisterData> call, Response<RegisterData> response) {
                if (response.isSuccessful()) {
                    try {
                        RegisterData registerData = response.body();
                        Log.e("respoRegis", "==res" + registerData);
                        if (null != registerData && registerData.statusCode == 200 && null != registerData.data) {
                            delegate.regisSuccess(registerData.message, registerData.data.id);
                            UserInstance.getInstance().setUser(registerData.data.id, registerData.data.mobileNo, registerData.data.tiqtoqId);
                        } else {
                            delegate.regisFailure(registerData.message);
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.regisFailure("Registration failed");
                    }
                } else {
                    delegate.regisFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<RegisterData> call, Throwable t) {
                try {
                    delegate.regisFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.regisFailure("Login failed. Try again");
                }
            }
        });
    }

    public static void verifyOtp(Map<String, Object> parameters,
                                 final Context context,
                                 final CommonInterfaces.otpDelegate delegate) {
        Call<OtpData> responseBodyCall = ApiClient.getInstance().getApiService().verifyOtp(parameters);
        responseBodyCall.enqueue(new Callback<OtpData>() {
            @Override
            public void onResponse(Call<OtpData> call, Response<OtpData> response) {
                if (response.isSuccessful()) {
                    try {
                        OtpData otpData = response.body();
                        Log.e("respoRegis", "==res" + otpData);
                        if (null != otpData) {
                            delegate.otpSuccess(otpData);
                        } else {
                            delegate.otpFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.otpFailure("otp failed");
                    }
                } else {
                    delegate.otpFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<OtpData> call, Throwable t) {
                try {
                    delegate.otpFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.otpFailure("Login failed. Try again");
                }
            }
        });
    }

    public static void forgetPassword(Map<String, String> parameters,
                                      final CommonInterfaces.forgetPasswordDelegate delegate) {
        Call<ForgetPasswordData> responseBodyCall = ApiClient.getInstance().getApiService().forgetpassword(parameters);
        responseBodyCall.enqueue(new Callback<ForgetPasswordData>() {
            @Override
            public void onResponse(Call<ForgetPasswordData> call, Response<ForgetPasswordData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    try {
                        ForgetPasswordData forgetPasswordData = response.body();
                        Log.e("respoRegis", "==res" + forgetPasswordData);
                        if (null != forgetPasswordData) {
                            delegate.forgetPassSuccess(forgetPasswordData);
                        } else {
                            delegate.forgetPassFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.forgetPassFailure("otp failed");
                    }
                } else {
                    delegate.forgetPassFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<ForgetPasswordData> call, Throwable t) {
                try {
                    delegate.forgetPassFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.forgetPassFailure("forget password failed. Try again");
                }
            }
        });
    }

    public static void verifyForgetPasswordOtp(Map<String, String> parameters,
                                               final CommonInterfaces.forgetPasswordOtpDelegate delegate) {
        Call<ForgetOtpData> responseBodyCall = ApiClient.getInstance().getApiService().verifyForgetOtp(parameters);
        responseBodyCall.enqueue(new Callback<ForgetOtpData>() {
            @Override
            public void onResponse(Call<ForgetOtpData> call, Response<ForgetOtpData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    try {
                        ForgetOtpData forgetOtpData = response.body();
                        Log.e("respoRegis", "==res" + forgetOtpData);
                        if (null != forgetOtpData) {
                            delegate.forgetPassSuccess(forgetOtpData);
                        } else {
                            delegate.forgetPassFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.forgetPassFailure("otp failed");
                    }
                } else {
                    delegate.forgetPassFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<ForgetOtpData> call, Throwable t) {
                try {
                    delegate.forgetPassFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.forgetPassFailure("forget password failed. Try again");
                }
            }
        });
    }

    public static void resendOtp(Map<String, String> parameters,
                                 final CommonInterfaces.ResendOtpDelegate delegate) {
        Call<BaseApiData> responseBodyCall = ApiClient.getInstance().getApiService().resendOtp(parameters);
        responseBodyCall.enqueue(new Callback<BaseApiData>() {
            @Override
            public void onResponse(Call<BaseApiData> call, Response<BaseApiData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    try {
                        BaseApiData baseApiData = response.body();
                        Log.e("respo Resend otp", "==res" + baseApiData);
                        if (null != baseApiData && baseApiData.statusCode == 200) {
                            delegate.ResendOtpSuccess(baseApiData);
                        } else {
                            delegate.ResendOtpFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.ResendOtpFailure("resend otp failed");
                    }
                } else {
                    delegate.ResendOtpFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<BaseApiData> call, Throwable t) {
                try {
                    delegate.ResendOtpFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.ResendOtpFailure("resend password failed. Try again");
                }
            }
        });
    }


    public static void getCategory(final CommonInterfaces.GetCategoryDelegate delegate) {
        Call<CategoryData> responseBodyCall = ApiClient.getInstance().getApiService().getCategory(SharedPref.getPrefsHelper().getAuth());
        responseBodyCall.enqueue(new Callback<CategoryData>() {
            @Override
            public void onResponse(Call<CategoryData> call, Response<CategoryData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    CategoryData categoryData = response.body();
                    if (null != categoryData && categoryData.statusCode == 200 && categoryData.categoryDataList.size() > 0) {
                        delegate.categorySuccess(categoryData);
                    } else {

                    }
                    delegate.categoryFailure("api failed");

                } else {
                    delegate.categoryFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<CategoryData> call, Throwable t) {
                try {
                    //  delegate.forgetPassFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    //   delegate.forgetPassFailure("forget password failed. Try again");
                }
            }
        });
    }

    public static void saveCategory(Map<String, String> requestParams, final CommonInterfaces.SaveCategoryDelegate delegate) {
        Call<SaveCategoryData> responseBodyCall = ApiClient.getInstance().getApiService().saveCategory(mAccessToken, requestParams);
        responseBodyCall.enqueue(new Callback<SaveCategoryData>() {
            @Override
            public void onResponse(Call<SaveCategoryData> call, Response<SaveCategoryData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    SaveCategoryData categoryData = response.body();
                    if (null != categoryData && categoryData.statusCode == 200) {
                        delegate.categorySuccess(categoryData);
                    } else {
                        delegate.categoryFailure(categoryData.message);
                    }
                } else {
                    delegate.categoryFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<SaveCategoryData> call, Throwable t) {
                try {
                    //  delegate.forgetPassFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    //   delegate.forgetPassFailure("forget password failed. Try again");
                }
            }
        });
    }

    public static void getTrendingVideos(String type, int pageNo, Map<String, String> requestParams, final CommonInterfaces.TrendingVideoDelegate delegate) {

        if (TextUtils.isEmpty(SharedPref.getPrefsHelper().getAuth())) {
            Call<VideoApiData> responseBodyCall = ApiClient.getInstance().getApiService().getWithoutTrendingVideos(pageNo, requestParams);
            responseBodyCall.enqueue(new Callback<VideoApiData>() {
                @Override
                public void onResponse(Call<VideoApiData> call, Response<VideoApiData> response) {
                    if (response.isSuccessful() && null != response.body()) {
                        VideoApiData videoApiData = response.body();
                        if (null != videoApiData && videoApiData.statusCode == 200) {
                            delegate.trendingVideoSuccess(videoApiData);
                        }
                    } else {
                        delegate.trendingVideoFailure(response.message());
                    }

                }

                @Override
                public void onFailure(Call<VideoApiData> call, Throwable t) {
                    try {
                        //  delegate.forgetPassFailure(call.execute().message().toString());
                    } catch (Exception e) {
                        e.printStackTrace();
                        //   delegate.forgetPassFailure("forget password failed. Try again");
                    }
                }
            });
        } else {

            if (type == Constants.FOLLOWING) {
                Call<VideoApiData> responseBodyCall = ApiClient.getInstance().getApiService().getFollowingVideos(SharedPref.getPrefsHelper().getAuth(), pageNo, requestParams);
                responseBodyCall.enqueue(new Callback<VideoApiData>() {
                    @Override
                    public void onResponse(Call<VideoApiData> call, Response<VideoApiData> response) {
                        if (response.isSuccessful() && null != response.body()) {
                            VideoApiData videoApiData = response.body();
                            if (null != videoApiData && videoApiData.statusCode == 200) {
                                delegate.trendingVideoSuccess(videoApiData);
                            }
                        } else {
                            delegate.trendingVideoFailure(response.message());
                        }

                    }

                    @Override
                    public void onFailure(Call<VideoApiData> call, Throwable t) {
                        try {
                            //  delegate.forgetPassFailure(call.execute().message().toString());
                        } catch (Exception e) {
                            e.printStackTrace();
                            //   delegate.forgetPassFailure("forget password failed. Try again");
                        }
                    }
                });
            } else {
                Call<VideoApiData> responseBodyCall = ApiClient.getInstance().getApiService().getTrendingVideos(SharedPref.getPrefsHelper().getAuth(), pageNo, requestParams);
                responseBodyCall.enqueue(new Callback<VideoApiData>() {
                    @Override
                    public void onResponse(Call<VideoApiData> call, Response<VideoApiData> response) {
                        if (response.isSuccessful() && null != response.body()) {
                            VideoApiData videoApiData = response.body();
                            if (null != videoApiData && videoApiData.statusCode == 200) {
                                delegate.trendingVideoSuccess(videoApiData);
                            }
                        } else {
                            delegate.trendingVideoFailure(response.message());
                        }

                    }

                    @Override
                    public void onFailure(Call<VideoApiData> call, Throwable t) {
                        try {
                            //  delegate.forgetPassFailure(call.execute().message().toString());
                        } catch (Exception e) {
                            e.printStackTrace();
                            //   delegate.forgetPassFailure("forget password failed. Try again");
                        }
                    }
                });
            }
        }
    }

    public static void saveLanguages(Map<String, String> requestParams, final CommonInterfaces.SaveLanguageDelegate delegate) {
        Call<SaveLanguageData> responseBodyCall = ApiClient.getInstance().getApiService().saveLanguages(SharedPref.getPrefsHelper().getAuth(), requestParams);
        responseBodyCall.enqueue(new Callback<SaveLanguageData>() {
            @Override
            public void onResponse(Call<SaveLanguageData> call, Response<SaveLanguageData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    SaveLanguageData saveLanguageData = response.body();
                    if (null != saveLanguageData && saveLanguageData.statusCode == 200) {
                        delegate.saveLanguageSuccess(saveLanguageData);
                    }
                } else {
                    delegate.saveLanguageFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<SaveLanguageData> call, Throwable t) {
                try {
                    //  delegate.forgetPassFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    //   delegate.forgetPassFailure("forget password failed. Try again");
                }
            }
        });
    }

    public static void getLanguages(final CommonInterfaces.LanguageDelegate delegate) {
        Call<LanguageApiData> responseBodyCall = ApiClient.getInstance().getApiService().getLanguages(SharedPref.getPrefsHelper().getAuth());
        responseBodyCall.enqueue(new Callback<LanguageApiData>() {
            @Override
            public void onResponse(Call<LanguageApiData> call, Response<LanguageApiData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    LanguageApiData languageApiData = response.body();
                    if (null != languageApiData && languageApiData.statusCode == 200) {
                        delegate.languageSuccess(languageApiData);
                    }
                } else {
                    delegate.languageFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<LanguageApiData> call, Throwable t) {
                try {
                    //  delegate.forgetPassFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    //   delegate.forgetPassFailure("forget password failed. Try again");
                }
            }
        });
    }

    public static void getProfile(Map<String, String> requestParams, final CommonInterfaces.ProfileDataDelegate delegate) {
        Call<ProfileData> responseBodyCall = ApiClient.getInstance().getApiService().getProfileInfo(SharedPref.getPrefsHelper().getAuth(), requestParams);
        responseBodyCall.enqueue(new Callback<ProfileData>() {
            @Override
            public void onResponse(Call<ProfileData> call, Response<ProfileData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    ProfileData profileData = response.body();
                    if (null != profileData && profileData.statusCode == 200) {
                        delegate.profileSuccess(profileData);
                    }
                } else {
                    delegate.profileFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<ProfileData> call, Throwable t) {

                try {
                    delegate.profileFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    //   delegate.forgetPassFailure("forget password failed. Try again");
                }
            }
        });
    }

    public static void likeUnLikeVideo(Map<String, String> parameters,
                                       final CommonInterfaces.LikeUnlikeDelegate delegate) {
        Call<BaseApiData> responseBodyCall = ApiClient.getInstance().getApiService().likeUnlikeVideo(SharedPref.getPrefsHelper().getAuth(), parameters);
        responseBodyCall.enqueue(new Callback<BaseApiData>() {
            @Override
            public void onResponse(Call<BaseApiData> call, Response<BaseApiData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    try {
                        BaseApiData baseApiData = response.body();
                        Log.e("respo like/unlike", "==res" + baseApiData);
                        if (null != baseApiData && baseApiData.statusCode == 200) {
                            delegate.LikeUnlikeSuccess(baseApiData);
                        } else {
                            delegate.LikeUnlikeFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.LikeUnlikeFailure("like/unlike failed");
                    }
                } else {
                    delegate.LikeUnlikeFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<BaseApiData> call, Throwable t) {
                try {
                    delegate.LikeUnlikeFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.LikeUnlikeFailure("resend password failed. Try again");
                }
            }
        });
    }

    public static void getVideoComments(Map<String, String> parameters,
                                        final CommonInterfaces.CommentVideoDelegate delegate) {
        Call<CommentApiData> responseBodyCall = ApiClient.getInstance().getApiService().getVideoComments(SharedPref.getPrefsHelper().getAuth(), parameters);
        responseBodyCall.enqueue(new Callback<CommentApiData>() {
            @Override
            public void onResponse(Call<CommentApiData> call, Response<CommentApiData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    try {
                        CommentApiData commentApiData = response.body();
                        Log.e("respo like/unlike", "==res" + commentApiData);
                        if (null != commentApiData && commentApiData.statusCode == 200) {
                            delegate.CommentVideoSuccess(commentApiData);
                        } else {
                            delegate.CommentVideoFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.CommentVideoFailure("get comment api failed");
                    }
                } else {
                    delegate.CommentVideoFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<CommentApiData> call, Throwable t) {
                try {
                    delegate.CommentVideoFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.CommentVideoFailure("comment api failed. Try again");
                }
            }
        });
    }

    public static void getProfileInfoVideo(long userId, final CommonInterfaces.ProfileInfoVideoDelegate delegate) {
        Map<String, String> requestParams = new HashMap<>();
        requestParams.put("user_id", String.valueOf(userId));
        requestParams.put("type", "V");
        Call<ProfileMediaData> responseBodyCall = ApiClient.getInstance().getApiService().getProfileInfoVideo(SharedPref.getPrefsHelper().getAuth(), requestParams);
        responseBodyCall.enqueue(new Callback<ProfileMediaData>() {
            @Override
            public void onResponse(Call<ProfileMediaData> call, Response<ProfileMediaData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    ProfileMediaData profileMediaData = response.body();
                    if (null != profileMediaData && profileMediaData.statusCode == 200) {
                        delegate.ProfileInfoVideoSuccess(profileMediaData);
                    }
                } else {
                    delegate.ProfileInfoVideoFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<ProfileMediaData> call, Throwable t) {

                try {
                    delegate.ProfileInfoVideoFailure(call.execute().message().toString());
                } catch (Exception e) {
                    delegate.ProfileInfoVideoFailure(t.getMessage());
                    e.printStackTrace();
                    //   delegate.forgetPassFailure("forget password failed. Try again");
                }
            }
        });
    }

    public static void getSound(final CommonInterfaces.SoundDelegate delegate) {
        Map<String, String> requestParams = new HashMap<>();
        requestParams.put("user_id", String.valueOf(SharedPref.getPrefsHelper().getUserId()));
        requestParams.put("type", "V");
        Call<SoundApiData> responseBodyCall = ApiClient.getInstance().getApiService().getSound(SharedPref.getPrefsHelper().getAuth());
        responseBodyCall.enqueue(new Callback<SoundApiData>() {
            @Override
            public void onResponse(Call<SoundApiData> call, Response<SoundApiData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    SoundApiData soundApiData = response.body();
                    if (null != soundApiData) {
                        delegate.SoundSuccess(soundApiData);
                    } else {
                        delegate.SoundFailure(response.message());
                    }
                } else {
                    delegate.SoundFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<SoundApiData> call, Throwable t) {

                try {
                    delegate.SoundFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    //   delegate.forgetPassFailure("forget password failed. Try again");
                }
            }
        });
    }

    public static void saveComment(Map<String, String> requestParams, final CommonInterfaces.SaveCommentDelegate delegate) {
        Call<SaveCommentData> responseBodyCall = ApiClient.getInstance().getApiService().saveComment(SharedPref.getPrefsHelper().getAuth(), requestParams);
        responseBodyCall.enqueue(new Callback<SaveCommentData>() {
            @Override
            public void onResponse(Call<SaveCommentData> call, Response<SaveCommentData> response) {
                if (response.isSuccessful() && null != response.body()) {
                    SaveCommentData saveCommentData = response.body();
                    if (null != saveCommentData && saveCommentData.statusCode == 200) {
                        delegate.SaveCommentSuccess(saveCommentData);
                    } else {
                        delegate.SaveCommentFailure(response.message());
                    }
                } else {
                    delegate.SaveCommentFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<SaveCommentData> call, Throwable t) {

                try {
                    delegate.SaveCommentFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    //   delegate.forgetPassFailure("forget password failed. Try again");
                }
            }
        });
    }

    public static void resetPassword(Map<String, String> parameters,
                                     final CommonInterfaces.ResetPasswordDelegate delegate) {
        Call<BaseApiData> responseBodyCall = ApiClient.getInstance().getApiService().changePassword(parameters);
        responseBodyCall.enqueue(new Callback<BaseApiData>() {
            @Override
            public void onResponse(Call<BaseApiData> call, Response<BaseApiData> response) {
                if (response.isSuccessful()) {
                    try {
                        BaseApiData baseApiData = response.body();
                        if (null != baseApiData && baseApiData.statusCode == 200) {
                            delegate.resetPasswordSuccess(baseApiData);
                        } else {
                            delegate.resetPasswordFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.resetPasswordFailure("otp failed");
                    }
                } else {
                    delegate.resetPasswordFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<BaseApiData> call, Throwable t) {
                try {
                    delegate.resetPasswordFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.resetPasswordFailure("Login failed. Try again");
                }
            }
        });
    }

    public static void followUnfollow(Map<String, String> parameters,
                                      final CommonInterfaces.FollowUnfollowDelegate delegate) {
        Call<BaseApiData> responseBodyCall = ApiClient.getInstance().getApiService().followUnfollow(SharedPref.getPrefsHelper().getAuth(), parameters);
        responseBodyCall.enqueue(new Callback<BaseApiData>() {
            @Override
            public void onResponse(Call<BaseApiData> call, Response<BaseApiData> response) {
                if (response.isSuccessful()) {
                    try {
                        BaseApiData baseApiData = response.body();
                        if (null != baseApiData && baseApiData.statusCode == 200) {
                            delegate.FollowUnfollowSuccess(baseApiData);
                        } else {
                            delegate.FollowUnfollowFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.FollowUnfollowFailure("otp failed");
                    }
                } else {
                    delegate.FollowUnfollowFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<BaseApiData> call, Throwable t) {
                try {
                    delegate.FollowUnfollowFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.FollowUnfollowFailure("Login failed. Try again");
                }
            }
        });
    }

    public static void saveProfile(Map<String, String> parameters,
                                   final CommonInterfaces.SaveProfileDelegate delegate) {
        Call<BaseApiData> responseBodyCall = ApiClient.getInstance().getApiService().saveProfile(SharedPref.getPrefsHelper().getAuth(), parameters);
        responseBodyCall.enqueue(new Callback<BaseApiData>() {
            @Override
            public void onResponse(Call<BaseApiData> call, Response<BaseApiData> response) {
                if (response.isSuccessful()) {
                    try {
                        BaseApiData baseApiData = response.body();
                        if (null != baseApiData && baseApiData.statusCode == 200) {
                            delegate.SaveProfileSuccess(baseApiData);
                        } else {
                            delegate.SaveProfileFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.SaveProfileFailure("save profile failed");
                    }
                } else {
                    delegate.SaveProfileFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<BaseApiData> call, Throwable t) {
                try {
                    delegate.SaveProfileFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.SaveProfileFailure("save profile failed. Try again");
                }
            }
        });
    }

    public static void likeComment(Map<String, String> parameters,
                                   final CommonInterfaces.LikeCommentDelegate delegate) {
        Call<BaseApiData> responseBodyCall = ApiClient.getInstance().getApiService().mediaCommentLike(SharedPref.getPrefsHelper().getAuth(), parameters);
        responseBodyCall.enqueue(new Callback<BaseApiData>() {
            @Override
            public void onResponse(Call<BaseApiData> call, Response<BaseApiData> response) {
                if (response.isSuccessful()) {
                    try {
                        BaseApiData baseApiData = response.body();
                        if (null != baseApiData && baseApiData.statusCode == 200) {
                            delegate.LikeCommentSuccess(baseApiData);
                        } else {
                            delegate.LikeCommentFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.LikeCommentFailure("like failed");
                    }
                } else {
                    delegate.LikeCommentFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<BaseApiData> call, Throwable t) {
                try {
                    delegate.LikeCommentFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.LikeCommentFailure("like failed. Try again");
                }
            }
        });
    }

    public static void getState(final CommonInterfaces.StateDelegate delegate) {
        Call<StateData> responseBodyCall = ApiClient.getInstance().getApiService().getState(SharedPref.getPrefsHelper().getAuth());
        responseBodyCall.enqueue(new Callback<StateData>() {
            @Override
            public void onResponse(Call<StateData> call, Response<StateData> response) {
                if (response.isSuccessful()) {
                    try {
                        StateData stateData = response.body();
                        if (null != stateData && stateData.statusCode == 200) {
                            delegate.StateSuccess(stateData);
                        } else {
                            delegate.StateFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.StateFailure("like failed");
                    }
                } else {
                    delegate.StateFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<StateData> call, Throwable t) {
                try {
                    delegate.StateFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.StateFailure("state failed. Try again");
                }
            }
        });
    }

    public static void uploadProfileImage(Map<String, String> requestParams, final CommonInterfaces.ProfileImageDelegate delegate) {
        Call<BaseApiData> responseBodyCall = ApiClient.getInstance().getApiService().uploadUserImage(SharedPref.getPrefsHelper().getAuth(), requestParams);
        responseBodyCall.enqueue(new Callback<BaseApiData>() {
            @Override
            public void onResponse(Call<BaseApiData> call, Response<BaseApiData> response) {
                if (response.isSuccessful()) {
                    try {
                        BaseApiData baseApiData = response.body();
                        if (null != baseApiData && baseApiData.statusCode == 200) {
                            delegate.ProfileImageSuccess(baseApiData);
                        } else {
                            delegate.ProfileImageFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.ProfileImageFailure("like failed");
                    }
                } else {
                    delegate.ProfileImageFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<BaseApiData> call, Throwable t) {
                try {
                    delegate.ProfileImageFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.ProfileImageFailure("state failed. Try again");
                }
            }
        });
    }

    public static void getFollowerUser(final CommonInterfaces.FollowUserDelegate delegate) {
        Call<FollowerUserData> responseBodyCall = ApiClient.getInstance().getApiService().getFollowerUser(SharedPref.getPrefsHelper().getAuth());
        responseBodyCall.enqueue(new Callback<FollowerUserData>() {
            @Override
            public void onResponse(Call<FollowerUserData> call, Response<FollowerUserData> response) {
                if (response.isSuccessful()) {
                    try {
                        FollowerUserData followerUserData = response.body();
                        if (null != followerUserData && followerUserData.statusCode == 200) {
                            delegate.FollowUserSuccess(followerUserData);
                        } else {
                            delegate.FollowUserFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.FollowUserFailure("follow user failed");
                    }
                } else {
                    delegate.FollowUserFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<FollowerUserData> call, Throwable t) {
                try {
                    delegate.FollowUserFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.FollowUserFailure("follow failed. Try again");
                }
            }
        });
    }

    public static void getReportData(final CommonInterfaces.ReportDelegate delegate) {
        Call<ReportData> responseBodyCall = ApiClient.getInstance().getApiService().getReportData(SharedPref.getPrefsHelper().getAuth());
        responseBodyCall.enqueue(new Callback<ReportData>() {
            @Override
            public void onResponse(Call<ReportData> call, Response<ReportData> response) {
                if (response.isSuccessful()) {
                    try {
                        ReportData stateData = response.body();
                        if (null != stateData && stateData.statusCode == 200) {
                            delegate.ReportSuccess(stateData);
                        } else {
                            delegate.ReportFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.ReportFailure("report failed");
                    }
                } else {
                    delegate.ReportFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<ReportData> call, Throwable t) {
                try {
                    delegate.ReportFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.ReportFailure("report failed. Try again");
                }
            }
        });
    }

    public static void reportMedia(Map<String, String> requestParams, final CommonInterfaces.ReportMediaDelegate delegate) {
        Call<BaseApiData> responseBodyCall = ApiClient.getInstance().getApiService().reportMedia(SharedPref.getPrefsHelper().getAuth(), requestParams);
        responseBodyCall.enqueue(new Callback<BaseApiData>() {
            @Override
            public void onResponse(Call<BaseApiData> call, Response<BaseApiData> response) {
                if (response.isSuccessful()) {
                    try {
                        BaseApiData stateData = response.body();
                        if (null != stateData && stateData.statusCode == 200) {
                            delegate.ReportMediaSuccess(stateData);
                        } else {
                            delegate.ReportMediaFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.ReportMediaFailure("report failed");
                    }
                } else {
                    delegate.ReportMediaFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<BaseApiData> call, Throwable t) {
                try {
                    delegate.ReportMediaFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.ReportMediaFailure("report failed. Try again");
                }
            }
        });
    }

    public static void getMediaSound(Map<String, String> requestParams, final CommonInterfaces.SoundMediaDelegate delegate) {
        Call<MediaSoundApiData> responseBodyCall = ApiClient.getInstance().getApiService().getMediaSound(SharedPref.getPrefsHelper().getAuth(), requestParams);
        responseBodyCall.enqueue(new Callback<MediaSoundApiData>() {
            @Override
            public void onResponse(Call<MediaSoundApiData> call, Response<MediaSoundApiData> response) {
                if (response.isSuccessful()) {
                    try {
                        MediaSoundApiData mediaSoundApiData = response.body();
                        if (null != mediaSoundApiData && mediaSoundApiData.statusCode == 200) {
                            delegate.SoundMediaSuccess(mediaSoundApiData);
                        } else {
                            delegate.SoundMediaFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.SoundMediaFailure("report failed");
                    }
                } else {
                    delegate.SoundMediaFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<MediaSoundApiData> call, Throwable t) {
                try {
                    delegate.SoundMediaFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.SoundMediaFailure("report failed. Try again");
                }
            }
        });
    }

    public static void getMediaSoundVideo(Map<String, String> requestParams, final CommonInterfaces.SoundVideoMediaDelegate delegate) {
        Call<MediaSoundVideoApiData> responseBodyCall = ApiClient.getInstance().getApiService().getMediaSoundVideo(SharedPref.getPrefsHelper().getAuth(), requestParams);
        responseBodyCall.enqueue(new Callback<MediaSoundVideoApiData>() {
            @Override
            public void onResponse(Call<MediaSoundVideoApiData> call, Response<MediaSoundVideoApiData> response) {
                if (response.isSuccessful()) {
                    try {
                        MediaSoundVideoApiData mediaSoundVideoApiData = response.body();
                        if (null != mediaSoundVideoApiData && mediaSoundVideoApiData.statusCode == 200) {
                            delegate.SoundVideoMediaSuccess(mediaSoundVideoApiData);
                        } else {
                            delegate.SoundVideoMediaFailure("api failed");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        delegate.SoundVideoMediaFailure("video failed");
                    }
                } else {
                    delegate.SoundVideoMediaFailure(response.message());
                }

            }

            @Override
            public void onFailure(Call<MediaSoundVideoApiData> call, Throwable t) {
                try {
                    delegate.SoundVideoMediaFailure(call.execute().message().toString());
                } catch (Exception e) {
                    e.printStackTrace();
                    delegate.SoundVideoMediaFailure("video failed. Try again");
                }
            }
        });
    }

}
