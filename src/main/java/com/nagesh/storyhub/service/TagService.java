package com.nagesh.storyhub.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.nagesh.storyhub.model.Tag;
import com.nagesh.storyhub.repository.TagRepository;

@Service
public class TagService {

	private final TagRepository tagRepository;

	public TagService(TagRepository tagRepository) {
		this.tagRepository = tagRepository;
	}

	public Tag createTag(String name) {

		Optional<Tag> existing = tagRepository.findByName(name);

		if (existing.isPresent()) {
			return existing.get();
		}

		Tag tag = new Tag();
		tag.setName(name);

		return tagRepository.save(tag);
	}

	public List<Tag> getAllTags() {
		return tagRepository.findAll();
	}
}
