package com.example.a51c_task1;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.a51c_task1.databinding.FragmentHomeBinding;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private List<NewsItem> allNews;
    private NewsAdapter newsAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        setupDummyData();
        setupRecyclerViews();
        setupListeners();
    }

    private void setupDummyData() {
        allNews = new ArrayList<>();
        allNews.add(new NewsItem(1, "Champions League Final", "Real Madrid takes on Dortmund in an epic clash.", "https://images.unsplash.com/photo-1508098682722-e99c43a406b2?q=80&w=1000&auto=format&fit=crop", "Football", true));
        allNews.add(new NewsItem(2, "NBA Playoffs Heat Up", "The Celtics dominate the Eastern Conference finals.", "https://images.unsplash.com/photo-1546519638-68e109498ffc?q=80&w=1000&auto=format&fit=crop", "Basketball", true));
        allNews.add(new NewsItem(3, "Cricket World Cup News", "India announces squad for the upcoming T20 World Cup.", "https://images.unsplash.com/photo-1531415074968-036ba1b575da?q=80&w=1000&auto=format&fit=crop", "Cricket", true));
        allNews.add(new NewsItem(4, "Transfer Deadline Day", "Latest updates from the football transfer market.", "https://images.unsplash.com/photo-1574629810360-7efbbe195018?q=80&w=1000&auto=format&fit=crop", "Football", false));
        allNews.add(new NewsItem(5, "F1 Monaco Grand Prix", "Leclerc secures a historic win on home soil.", "https://images.unsplash.com/photo-1532906607239-e1bc1459958d?q=80&w=1000&auto=format&fit=crop", "F1", false));
        allNews.add(new NewsItem(6, "Grand Slam Updates", "Top seeds advance in the French Open second round.", "https://images.unsplash.com/photo-1595435064222-45222896c4ca?q=80&w=1000&auto=format&fit=crop", "Tennis", false));
    }

    private void setupRecyclerViews() {
        // Featured matches (Horizontal)
        List<NewsItem> featuredItems = allNews.stream().filter(NewsItem::isFeatured).collect(Collectors.toList());
        FeaturedAdapter featuredAdapter = new FeaturedAdapter(featuredItems, this::navigateToDetail);
        binding.rvFeatured.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        binding.rvFeatured.setAdapter(featuredAdapter);

        // Latest news (Vertical)
        newsAdapter = new NewsAdapter(new ArrayList<>(allNews), this::navigateToDetail);
        binding.rvNews.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.rvNews.setAdapter(newsAdapter);
    }

    private void setupListeners() {
        binding.btnBookmarks.setOnClickListener(v -> 
            Navigation.findNavController(v).navigate(R.id.action_homeFragment_to_bookmarksFragment)
        );

        binding.searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterNews(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filterNews(String query) {
        List<NewsItem> filteredList = allNews.stream()
                .filter(item -> item.getTitle().toLowerCase().contains(query.toLowerCase()) || 
                               item.getCategory().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
        newsAdapter.updateList(filteredList);
    }

    private void navigateToDetail(NewsItem item) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("newsItem", item);
        Navigation.findNavController(requireView()).navigate(R.id.action_homeFragment_to_detailFragment, bundle);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
