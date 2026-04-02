package com.fidzulu.product.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Domain class representing a product category.
 * Supports a self-referential parent/child hierarchy.
 * Maps to the categories table.
 */
@Getter
@NoArgsConstructor
public class Category {

    private Long id;

    @Setter
    private String name;

    @Setter
    private String description;

    private Category parent;

    private List<Category> children = new ArrayList<>();

    public Category(Long id, String name, String description, Category parent) {
        this.id = id;
        this.name = name;
        this.description = description;
        setParent(parent);
    }

    public void setParent(Category parent) {
        if (parent == this) {
            throw new IllegalArgumentException("A category cannot be its own parent");
        }
        if (this.parent != null) {
            this.parent.children.remove(this);
        }
        this.parent = parent;
        if (parent != null && !parent.children.contains(this)) {
            parent.children.add(this);
        }
    }

    public void addChild(Category child) {
        if (!this.children.contains(child)) {
            child.setParent(this);
        }
    }

    public void removeChild(Category child) {
        if (this.children.contains(child)) {
            child.setParent(null);
        }
    }
}
