package com.app.tiqtoq.fragment;

import android.app.ProgressDialog;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;

import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;

import com.app.tiqtoq.R;
import com.app.tiqtoq.adapter.SoundAdapter;
import com.app.tiqtoq.databinding.FragmentSoundBinding;
import com.app.tiqtoq.model.MediaSoundApiData;
import com.app.tiqtoq.model.MediaSoundVideoApiData;
import com.app.tiqtoq.model.ProfileVideoData;
import com.app.tiqtoq.model.SoundData;
import com.app.tiqtoq.network.CommonInterfaces;
import com.app.tiqtoq.network.RestApiManager;
import com.app.tiqtoq.util.DownloadProgressDialog;
import com.app.tiqtoq.util.VideoDownload;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

public class SoundFragment extends Fragment {
    long soundId;

    public SoundFragment(long id) {
        soundId = id;
    }

    public interface SoundClickCallBack {
        public void onSoundSelect(ProfileVideoData videoData, int position);
    }

    FragmentSoundBinding binding;
    ProgressDialog mProgressDialog;
    MediaPlayer mp;
    SoundData currentSoundData;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_sound, container, false);
        View view = binding.getRoot();
        initComponents();
        getData();
        getVideosData();
        return view;
    }

    void setLoaderVisiblity(boolean visibilty) {
        binding.loader.setVisibility(visibilty ? View.VISIBLE : View.GONE);
    }

    void getVideosData() {
        setLoaderVisiblity(true);
        Map<String, String> requestParams = new HashMap<>();
        requestParams.put("sound_id", String.valueOf(soundId));
        RestApiManager.getMediaSoundVideo(requestParams, new CommonInterfaces.SoundVideoMediaDelegate() {
            @Override
            public void SoundVideoMediaSuccess(MediaSoundVideoApiData mediaSoundVideoApiData) {
                setLoaderVisiblity(false);
                if (null != mediaSoundVideoApiData) {
                    binding.soundRecyclerview.setAdapter(new SoundAdapter(getActivity(), new SoundClickCallBack() {
                        @Override
                        public void onSoundSelect(ProfileVideoData videoData, int position) {
                            if (mp != null && mp.isPlaying()) {
                                mp.pause();
                                binding.playPause.setImageResource(R.drawable.exo_controls_play);
                            }
                            final FragmentManager fragmentManager = getActivity().getSupportFragmentManager();
                            fragmentManager.beginTransaction()
                                    .add(R.id.container, new ProfileVideoFragment(mediaSoundVideoApiData.videoData, false, position, new ProfileVideoFragment.DataCallback() {
                                        @Override
                                        public void setLoaderVisibility(boolean visibility) {

                                        }
                                    }), ProfileVideoFragment.class.toString())
                                    .addToBackStack(ProfileVideoFragment.class.toString())
                                    .commit();

                        }
                    }, mediaSoundVideoApiData.videoData));
                }
            }

            @Override
            public void SoundVideoMediaFailure(String error) {
                setLoaderVisiblity(false);
            }
        });
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (null != mp) {
            mp.stop();
            mp.release();
        }
    }

    void getData() {
        setProgressDialogVisibility(true);
        binding.soundInfoContainer.setVisibility(View.INVISIBLE);
        Map<String, String> requestParams = new HashMap<>();
        requestParams.put("sound_id", String.valueOf(soundId));
        RestApiManager.getMediaSound(requestParams, new CommonInterfaces.SoundMediaDelegate() {
            @Override
            public void SoundMediaSuccess(MediaSoundApiData mediaSoundApiData) {
                setProgressDialogVisibility(false);
                binding.soundInfoContainer.setVisibility(View.VISIBLE);
                if (null != mediaSoundApiData && null != mediaSoundApiData.data && !TextUtils.isEmpty(mediaSoundApiData.data.soundFile)) {
                    currentSoundData = mediaSoundApiData.data;
                    playSound(mediaSoundApiData.data.soundFile);

                    if (!TextUtils.isEmpty(mediaSoundApiData.data.soundImage)) {
                        RequestOptions options = new RequestOptions()
                                .centerCrop()
                                .placeholder(R.drawable.circle_white)
                                .error(R.drawable.circle_white);
                        Glide.with(getActivity()).load(mediaSoundApiData.data.soundImage).apply(options).into(binding.soundImg);
                    }
                    binding.title.setText(mediaSoundApiData.data.title);
                    binding.description.setText(mediaSoundApiData.data.description);
                }
            }

            @Override
            public void SoundMediaFailure(String error) {
                setProgressDialogVisibility(false);
            }
        });
    }

    public void setProgressDialogVisibility(boolean visibility) {
        if (null == mProgressDialog) {
            mProgressDialog = getProgressDialog();
        }
        if (null != mProgressDialog) {
            if (visibility) {
                mProgressDialog.show();
            } else {
                mProgressDialog.dismiss();
                mProgressDialog = null;
            }
        }
    }

    ProgressDialog getProgressDialog() {
        ProgressDialog dialog = new ProgressDialog(getActivity());
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setTitle("Loading");
        dialog.setMessage("Loading. Please wait...");
        dialog.setIndeterminate(true);
        dialog.setCanceledOnTouchOutside(false);
        return dialog;
    }

    void onBackPress() {
        getActivity().getSupportFragmentManager().popBackStackImmediate();
    }

    void initComponents() {

        binding.userRingtone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (null != currentSoundData && !TextUtils.isEmpty(currentSoundData.soundFile)) {
                    new VideoDownload(getActivity(), new DownloadProgressDialog(getActivity()), currentSoundData.soundFile).execute(currentSoundData.soundFile);
                }
            }
        });

        binding.soundRecyclerview.setLayoutManager(new GridLayoutManager(getContext(), 3));

        binding.playPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mp != null && mp.isPlaying()) {
                    mp.pause();
                    binding.playPause.setImageResource(R.drawable.exo_controls_play);
                } else {
                    if (null != mp) {
                        mp.start();
                        binding.playPause.setImageResource(R.drawable.exo_controls_pause);
                    }

                }
            }
        });

        binding.backImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPress();
            }
        });

        binding.seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {

            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (mp.isPlaying()) {
                    mp.seekTo(binding.seekBar.getProgress());
                }
            }
        });

    }

    void playSound(String sound) {
        try {
//            if (mp != null && mp.isPlaying()) {
//                mp.stop();
//                mp.reset();
//                mp.release();
//            }

            //mp = MediaPlayer.create(getActivity(), Uri.parse(sound));
            mp = new MediaPlayer();
            //  mp.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mp.setDataSource(sound);//Write your location here
            mp.prepare();
            binding.seekBar.setProgress(0);
            binding.seekBar.setMax(mp.getDuration());
            //  mp.start();
            // binding.playPause.setImageResource(R.drawable.exo_controls_pause);


            new Timer().scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {

                    if (null != getActivity()) {
                        getActivity().runOnUiThread(new Runnable() {
                            public void run() {
                                if (mp != null && mp.isPlaying()) {
                                    long time = mp.getDuration() - mp.getCurrentPosition();
                                    if (time > 1000) {
                                        time = time / 1000;
                                    } else {
                                        time = 0;
                                    }
                                    final long timeShown = (time > 120) ? 0 : time;
                                    binding.seekBar.setProgress(mp.getCurrentPosition());
                                    binding.timeRemain.setText(String.valueOf(timeShown));
                                }

                            }
                        });
                    }

                }
            }, 0, 1000);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
