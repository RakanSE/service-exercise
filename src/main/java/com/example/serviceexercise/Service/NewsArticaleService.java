package com.example.serviceexercise.Service;

import com.example.serviceexercise.Model.NewsArticale;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class NewsArticaleService {

    ArrayList<NewsArticale> articles = new ArrayList<>();

    public ArrayList<NewsArticale> getAllArticles(){
        return articles;
    }

    public void addArticle(NewsArticale article){
        article.setIsPublished(false);
        article.setPublishDate(null);
        articles.add(article);
    }

    public boolean updateArticle(String id, NewsArticale article){
        for (int i = 0; i < articles.size(); i++){
            if (articles.get(i).getId().equals(id)){
                articles.set(i, article);
                return true;
            }
        }
        return false;
    }

    public boolean deleteArticle(String id){
        for (int i = 0; i < articles.size(); i++){
            if (articles.get(i).getId().equals(id)){
                articles.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean publishArticle(String id){
        for (NewsArticale article : articles){
            if (article.getId().equals(id)){
                article.setIsPublished(true);
                article.setPublishDate(LocalDate.now());
                return true;
            }
        }
        return false;
    }

    public ArrayList<NewsArticale> getPublishedArticles(){
        ArrayList<NewsArticale> result = new ArrayList<>();
        for (NewsArticale article : articles){
            if (article.getIsPublished()){
                result.add(article);
            }
        }
        return result;
    }

    public ArrayList<NewsArticale> getByCategory(String category){
        ArrayList<NewsArticale> result = new ArrayList<>();
        for (NewsArticale article : articles){
            if (article.getCategory().equals(category)){
                result.add(article);
            }
        }
        return result;
    }
}