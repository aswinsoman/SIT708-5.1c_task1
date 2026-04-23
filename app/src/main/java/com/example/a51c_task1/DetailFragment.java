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
import com.bumptech.glide.Glide;
import com.example.a51c_task1.databinding.FragmentDetailBinding;
import java.util.ArrayList;
import java.util.List;

public class DetailFragment extends Fragment {

    private FragmentDetailBinding binding;
    private BookmarkManager bookmarkManager;
    private NewsItem currentNews;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bookmarkManager = new BookmarkManager(requireContext());

        if (getArguments() != null) {
            currentNews = getArguments().getParcelable("newsItem");
            if (currentNews != null) {
                displayNews(currentNews);
                setupRelatedStories();
            }
        }

        binding.btnBack.setOnClickListener(v -> Navigation.findNavController(v).navigateUp());
        
        updateBookmarkIcon();
        binding.btnBookmark.setOnClickListener(v -> {
            if (bookmarkManager.isBookmarked(currentNews.getId())) {
                bookmarkManager.removeBookmark(currentNews.getId());
            } else {
                bookmarkManager.addBookmark(currentNews);
            }
            updateBookmarkIcon();
        });
    }

    private void displayNews(NewsItem item) {
        binding.detailTitle.setText(item.getTitle());
        binding.detailDescription.setText(item.getDescription());
        Glide.with(this).load(item.getImageUrl()).into(binding.detailImage);
    }

    private void updateBookmarkIcon() {
        if (currentNews != null && bookmarkManager.isBookmarked(currentNews.getId())) {
            binding.btnBookmark.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            binding.btnBookmark.setImageResource(android.R.drawable.btn_star_big_off);
        }
    }

    private void setupRelatedStories() {
        // Dummy related stories
        List<NewsItem> related = new ArrayList<>();
        related.add(new NewsItem(101, "Related News 1", "Description for related news 1", "https://images.unsplash.com/photo-1517649763962-0c623066013b?q=80&w=1000&auto=format&fit=crop", "Sports", false));
        related.add(new NewsItem(102, "Related News 2", "Description for related news 2", "https://images.unsplash.com/photo-1461896836934-ffe607ba8211?q=80&w=1000&auto=format&fit=crop", "Sports", false));

        NewsAdapter adapter = new NewsAdapter(related, item -> {
            Bundle bundle = new Bundle();
            bundle.putParcelable("newsItem", item);
            Navigation.findNavController(requireView()).navigate(R.id.detailFragment, bundle);
        });
        binding.rvRelated.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvRelated.setAdapter(adapter);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
