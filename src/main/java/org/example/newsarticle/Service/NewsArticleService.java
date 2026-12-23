package org.example.newsarticle.Service;

import org.example.newsarticle.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class NewsArticleService {

    private final ArrayList<NewsArticle> articles = new ArrayList<>();


    public ArrayList<NewsArticle> getArticles() {
        return articles;
    }

    public void addArticle(NewsArticle article) {
        articles.add(article);
    }

    public boolean updateArticle(String id, NewsArticle newArticle) {
        for (int i = 0; i < articles.size(); i++) {
            if (articles.get(i).getId().equals(id)) {
                articles.set(i, newArticle);
                return true;
            }
        }
        return false;
    }

    public boolean deleteArticle(String id) {
        for (int i = 0; i < articles.size(); i++) {
            if (articles.get(i).getId().equals(id)) {
                articles.remove(i);
                return true;
            }
        }
        return false;
    }

    public NewsArticle getArticleById(String id) {
        for (NewsArticle a : articles) {
            if (a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }

    public void publishArticle(NewsArticle article) {
        article.setIsPublished(true);
        article.setPublishDate(LocalDate.now());
    }

    public ArrayList<NewsArticle> getPublishedArticles() {
        ArrayList<NewsArticle> result = new ArrayList<>();
        for (NewsArticle a : articles) {
            if (a.getIsPublished()) {
                result.add(a);
            }
        }
        return result;
    }

    public ArrayList<NewsArticle> getByCategory(String category) {
        ArrayList<NewsArticle> result = new ArrayList<>();
        for (NewsArticle a : articles) {
            if (a.getCategory().equalsIgnoreCase(category)) {
                result.add(a);
            }
        }
        return result;
    }
}