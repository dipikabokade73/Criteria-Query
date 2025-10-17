package com.example.criteria.service;

import com.example.criteria.entity.Item;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ItemService {

    @PersistenceContext
    private EntityManager entityManager;

    // Get all items
    public List<Item> getAllItems() {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Item> cq = cb.createQuery(Item.class);
        Root<Item> root = cq.from(Item.class);
        cq.select(root);
        return entityManager.createQuery(cq).getResultList();
    }

    // Get items with price > given amount
    public List<Item> getItemsPriceGreaterThan(int price) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Item> cq = cb.createQuery(Item.class);
        Root<Item> root = cq.from(Item.class);
        cq.select(root).where(cb.gt(root.get("itemPrice"), price));
        return entityManager.createQuery(cq).getResultList();
    }

    // Get items where name contains a keyword
    public List<Item> getItemsByNameContains(String keyword) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Item> cq = cb.createQuery(Item.class);
        Root<Item> root = cq.from(Item.class);
        cq.select(root).where(cb.like(cb.lower(root.get("itemName")), "%" + keyword.toLowerCase() + "%"));
        return entityManager.createQuery(cq).getResultList();
    }

    // Get items within a price range
    public List<Item> getItemsByPriceRange(int min, int max) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Item> cq = cb.createQuery(Item.class);
        Root<Item> root = cq.from(Item.class);
        cq.select(root).where(cb.between(root.get("itemPrice"), min, max));
        return entityManager.createQuery(cq).getResultList();
    }

    // Combine conditions using AND / OR
    public List<Item> getItemsByNameAndPrice(String keyword, int minPrice) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Item> cq = cb.createQuery(Item.class);
        Root<Item> root = cq.from(Item.class);

        Predicate nameLike = cb.like(cb.lower(root.get("itemName")), "%" + keyword.toLowerCase() + "%");
        Predicate priceGreater = cb.gt(root.get("itemPrice"), minPrice);

        cq.select(root).where(cb.and(nameLike, priceGreater));
        return entityManager.createQuery(cq).getResultList();
    }
}
