package org.example.userservice.assembler;

import org.example.userservice.web.UserController;
import org.example.userservice.dto.UserResponse;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class UserModelAssembler implements RepresentationModelAssembler<UserResponse, EntityModel<UserResponse>> {

    @Override
    public EntityModel<UserResponse> toModel(UserResponse entity) {
        return EntityModel.of(entity,
                linkTo(methodOn(UserController.class).getById(entity.getId())).withSelfRel(),
                linkTo(methodOn(UserController.class).getAll()).withRel("collection"));
    }
}