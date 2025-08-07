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
import com.app.tiqtoq.model.ReportData;
import com.app.tiqtoq.model.SaveCategoryData;
import com.app.tiqtoq.model.SaveCommentData;
import com.app.tiqtoq.model.SaveLanguageData;
import com.app.tiqtoq.model.SoundApiData;
import com.app.tiqtoq.model.StateData;
import com.app.tiqtoq.model.VideoApiData;


public class CommonInterfaces {

    public interface LoginDelegate {
        void loginSuccess(LoginData loginData);

        void loginFailure(String error);
    }

    public interface otpDelegate {
        void otpSuccess(OtpData otpData);

        void otpFailure(String error);
    }

    public interface ResetPasswordDelegate {
        void resetPasswordSuccess(BaseApiData baseApiData);

        void resetPasswordFailure(String error);
    }

    public interface FollowUnfollowDelegate {
        void FollowUnfollowSuccess(BaseApiData baseApiData);

        void FollowUnfollowFailure(String error);
    }

    public interface SaveProfileDelegate {
        void SaveProfileSuccess(BaseApiData baseApiData);

        void SaveProfileFailure(String error);
    }

    public interface LikeCommentDelegate {
        void LikeCommentSuccess(BaseApiData baseApiData);

        void LikeCommentFailure(String error);
    }

    public interface ReportMediaDelegate {
        void ReportMediaSuccess(BaseApiData baseApiData);

        void ReportMediaFailure(String error);
    }

    public interface SoundMediaDelegate {
        void SoundMediaSuccess(MediaSoundApiData baseApiData);

        void SoundMediaFailure(String error);
    }

    public interface SoundVideoMediaDelegate {
        void SoundVideoMediaSuccess(MediaSoundVideoApiData mediaSoundVideoApiData);

        void SoundVideoMediaFailure(String error);
    }

    public interface StateDelegate {
        void StateSuccess(StateData stateData);

        void StateFailure(String error);
    }

    public interface ReportDelegate {
        void ReportSuccess(ReportData stateData);

        void ReportFailure(String error);
    }

    public interface ProfileImageDelegate {
        void ProfileImageSuccess(BaseApiData baseApiData);

        void ProfileImageFailure(String error);
    }

    public interface FollowUserDelegate {
        void FollowUserSuccess(FollowerUserData followerUserData);

        void FollowUserFailure(String error);
    }

    public interface forgetPasswordDelegate {
        void forgetPassSuccess(ForgetPasswordData forgetPasswordData);

        void forgetPassFailure(String error);
    }

    public interface forgetPasswordOtpDelegate {
        void forgetPassSuccess(ForgetOtpData forgetOtpData);

        void forgetPassFailure(String error);
    }

    public interface ResendOtpDelegate {
        void ResendOtpSuccess(BaseApiData baseApiData);

        void ResendOtpFailure(String error);
    }

    public interface LikeUnlikeDelegate {
        void LikeUnlikeSuccess(BaseApiData baseApiData);

        void LikeUnlikeFailure(String error);
    }

    public interface CommentVideoDelegate {
        void CommentVideoSuccess(CommentApiData commentApiData);

        void CommentVideoFailure(String error);
    }

    public interface RegistrationDelegate {

        public void regisSuccess(String msg, long user_id);

        public void regisFailure(String failedResp);
    }

    public interface GetCategoryDelegate {
        void categorySuccess(CategoryData categoryData);

        void categoryFailure(String error);
    }

    public interface SaveCategoryDelegate {
        void categorySuccess(SaveCategoryData saveCategoryData);

        void categoryFailure(String error);
    }

    public interface TrendingVideoDelegate {
        void trendingVideoSuccess(VideoApiData videoApiData);

        void trendingVideoFailure(String error);
    }

    public interface LanguageDelegate {
        void languageSuccess(LanguageApiData languageApiData);

        void languageFailure(String error);
    }

    public interface SaveLanguageDelegate {
        void saveLanguageSuccess(SaveLanguageData saveLanguageData);

        void saveLanguageFailure(String error);
    }

    public interface ProfileDataDelegate {
        void profileSuccess(ProfileData profileData);

        void profileFailure(String error);
    }

    public interface ProfileInfoVideoDelegate {
        void ProfileInfoVideoSuccess(ProfileMediaData profileMediaData);

        void ProfileInfoVideoFailure(String error);
    }

    public interface SoundDelegate {
        void SoundSuccess(SoundApiData soundApiData);

        void SoundFailure(String error);
    }

    public interface SaveCommentDelegate {
        void SaveCommentSuccess(SaveCommentData saveCommentData);

        void SaveCommentFailure(String error);
    }

    public interface getAppUpdateInfo {

        public void successAppUpdateInfo(String resp, String versionName, String versionCode);

        public void failure(String failedResp);
    }


    public interface RecyclerClickDelegate {
        public void recyclerItemDelegate(String data);

    }


 /*   public interface ArticleListDelegate {
        void successCategoryWiseList(ArrayList<ArticlesCategoryWiseBean> categoryWiseBeanArrayList);

        void failure(String error);
    }*/


}
