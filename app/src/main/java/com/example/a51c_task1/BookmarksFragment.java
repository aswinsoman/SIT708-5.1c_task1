package com.example.a51c_task1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.a51c_task1.databinding.FragmentBookmarksBinding;
import java.util.List;

public class BookmarksFragment extends Fragment {

    private FragmentBookmarksBinding binding;
    private BookmarkManager bookmarkManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentBookmarksBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bookmarkManager = new BookmarkManager(requireContext());
        setupRecyclerView();
    }

    private void setupRecyclerView() {
        List<NewsItem> bookmarks = bookmarkManager.getBookmarks();
        if (bookmarks.isEmpty()) {
            binding.tvEmpty.setVisibility(View.VISIBLE);
            binding.rvBookmarks.setVisibility(View.GONE);
        } else {
            binding.tvEmpty.setVisibility(View.GONE);
            binding.rvBookmarks.setVisibility(View.VISIBLE);
            
            NewsAdapter adapter = new NewsAdapter(bookmarks, item -> {
                Bundle bundle = new Bundle();
                bundle.putParcelable("newsItem", item);
                Navigation.findNavController(requireView()).navigate(R.id.action_bookmarksFragment_to_detailFragment, bundle);
            });
            binding.rvBookmarks.setLayoutManager(new LinearLayoutManager(requireContext()));
            binding.rvBookmarks.setAdapter(adapter);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
