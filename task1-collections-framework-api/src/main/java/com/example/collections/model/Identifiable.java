package com.example.collections.model;

/** Anything stored in a repository must expose a unique id. */
public interface Identifiable<ID> {
    ID getId();
}
