package com.app.tiqtoq.network;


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

import org.json.JSONObject;

import java.util.Map;

import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;


public interface ApiInterface {


    @GET("getArunDataEmployee")
    Call<ResponseBody> getArunData();

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/register")
    Call<RegisterData> registration(@Body Map<String, String> parameters);


    @POST("updateProfile")
    Call<ResponseBody> updateProfile(@Body RequestBody parameters);

    @Headers("Authorization: Bearer eyJ0eXAiOiJKV1QiLCJhbGciOiJSUzI1NiJ9")
    @POST("auth/login")
    Call<LoginData> login(@Body Map<String, String> parameters);


    @POST("auth/forgot_password_mobile")
    Call<ForgetPasswordData> forgetpassword(@Body Map<String, String> parameters);

    @POST("auth/verify_forgot_password_otp")
    Call<ForgetOtpData> verifyForgetOtp(@Body Map<String, String> parameters);

    @POST("auth/resend_otp")
    Call<BaseApiData> resendOtp(@Body Map<String, String> parameters);

    @POST("auth/media_like")
    Call<BaseApiData> likeUnlikeVideo(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/media_comments")
    Call<CommentApiData> getVideoComments(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/update_new_password")
    Call<BaseApiData> changePassword(@Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/verify_otp")
    Call<OtpData> verifyOtp(@Body Map<String, Object> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/follow_user_save")
    Call<BaseApiData> followUnfollow(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/media_comment_like")
    Call<BaseApiData> mediaCommentLike(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/upload_user_picture")
    Call<BaseApiData> uploadUserImage(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/report_media")
    Call<BaseApiData> reportMedia(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/following_user_list")
    Call<FollowerUserData> getFollowerUser(@Header("Authorization") String authToken);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/states")
    Call<StateData> getState(@Header("Authorization") String authToken);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/reports")
    Call<ReportData> getReportData(@Header("Authorization") String authToken);

    @POST("get_wallet_amount")
    Call<ResponseBody> get_wallet_amount(@Body RequestBody parameters);


    @POST("forgot_password")
    Call<ResponseBody> generateOtpByMobileNo(@Body RequestBody parameters);

    @POST("auth/categories")
    Call<CategoryData> getCategory(@Header("Authorization") String authToken);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/save_categories")
    Call<SaveCategoryData> saveCategory(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/all_media")
    Call<VideoApiData> getTrendingVideos(@Header("Authorization") String authToken, @Query("page") int pageNo, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/following_media")
    Call<VideoApiData> getFollowingVideos(@Header("Authorization") String authToken, @Query("page") int pageNo, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/all_non_auth_media")
    Call<VideoApiData> getWithoutTrendingVideos(@Query("page") int pageNo, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/languages")
    Call<LanguageApiData> getLanguages(@Header("Authorization") String authToken);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/save_languages")
    Call<SaveLanguageData> saveLanguages(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/user")
    Call<ProfileData> getProfileInfo(@Header("Authorization") String authToken, @Body Map<String, String> requestParams);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/user_media")
    Call<ProfileMediaData> getProfileInfoVideo(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/sounds")
    Call<SoundApiData> getSound(@Header("Authorization") String authToken);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/sound")
    Call<MediaSoundApiData> getMediaSound(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/original_sound_media")
    Call<MediaSoundVideoApiData> getMediaSoundVideo(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/all_media")
    Call<VideoApiData> getProfileVideos(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @POST("auth/save_media_comment")
    Call<SaveCommentData> saveComment(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @POST("auth/save_user")
    Call<BaseApiData> saveProfile(@Header("Authorization") String authToken, @Body Map<String, String> parameters);

    @Headers("X-Requested-With:XMLHttpRequest")
    @POST("auth/upload_media")
    Call<JSONObject> uploadVideoFile(@Header("Authorization") String authToken, @Body RequestBody parameters);


}
