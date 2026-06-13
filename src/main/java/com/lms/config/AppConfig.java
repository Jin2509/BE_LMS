package com.lms.config;

import com.lms.domain.discussion.dto.DiscussionDto;
import com.lms.domain.discussion.entity.Discussion;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        
        // Configure to skip null values and use strict matching
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STANDARD)
                .setSkipNullEnabled(true);
        
        // Skip lazy-loaded collections in entities that we'll handle manually
        modelMapper.typeMap(Discussion.class, DiscussionDto.class)
                .addMappings(mapper -> mapper.skip(DiscussionDto::setReplies));
        
        return modelMapper;
    }
}
