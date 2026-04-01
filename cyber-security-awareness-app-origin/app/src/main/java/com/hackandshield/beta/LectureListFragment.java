package com.hackandshield.beta;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

public class LectureListFragment extends Fragment {

    public LectureListFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment (see XML below)
        return inflater.inflate(R.layout.fragment_lecture_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ListView listView = view.findViewById(R.id.listViewLectures);

        // Sample lectures and their corresponding URLs
        final String[] lectures = new String[]{"Introduction", "What is Cyber Security? How it Works", "Types of Cyber Threats"};
        final String[] lectureUrls = new String[]{
                "https://res.cloudinary.com/dfgbj2tb9/video/upload/i4tz7dydwyw9j6qa48wg.mp4",
                "https://res.cloudinary.com/dfgbj2tb9/video/upload/qoyv3j2qcguiwz66gc0p.mp4",
                "https:/wscubetechapps.com/android-course/android_11v.mp4"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_list_item_1, lectures);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View itemView, int position, long id) {
                // Prepare to navigate to the LectureVideosFragment.
                // Pass the selected lecture URL so that the video fragment can load the proper video.
                Bundle bundle = new Bundle();
                bundle.putString("lecture_url", lectureUrls[position]);

                LectureVideosFragment lectureVideosFragment = new LectureVideosFragment();
                lectureVideosFragment.setArguments(bundle);

                // Replace the current fragment with LectureVideosFragment
                FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.main, lectureVideosFragment);
                transaction.addToBackStack(null); // so the user can navigate back
                transaction.commit();
            }
        });
    }
}
