package com.jobshop.platform.user.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * FollowToggleVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class FollowToggleVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long targetUserId;

    private Boolean followed;

    private Long followersCount;

    private UserProfileVTO targetUser;

    public FollowToggleVTO targetUserId(Long targetUserId) {
        this.targetUserId = targetUserId;
        return this;
    }

    /**
     * Get targetUserId
     *
     * @return targetUserId
     */

    @Schema(name = "targetUserId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("targetUserId")
    public Long getTargetUserId() {
        return targetUserId;
    }

    public void setTargetUserId(Long targetUserId) {
        this.targetUserId = targetUserId;
    }

    public FollowToggleVTO followed(Boolean followed) {
        this.followed = followed;
        return this;
    }

    /**
     * Get followed
     *
     * @return followed
     */

    @Schema(name = "followed", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("followed")
    public Boolean getFollowed() {
        return followed;
    }

    public void setFollowed(Boolean followed) {
        this.followed = followed;
    }

    public FollowToggleVTO followersCount(Long followersCount) {
        this.followersCount = followersCount;
        return this;
    }

    /**
     * Get followersCount
     *
     * @return followersCount
     */

    @Schema(name = "followersCount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("followersCount")
    public Long getFollowersCount() {
        return followersCount;
    }

    public void setFollowersCount(Long followersCount) {
        this.followersCount = followersCount;
    }

    public FollowToggleVTO targetUser(UserProfileVTO targetUser) {
        this.targetUser = targetUser;
        return this;
    }

    /**
     * Get targetUser
     *
     * @return targetUser
     */
    @Valid
    @Schema(name = "targetUser", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("targetUser")
    public UserProfileVTO getTargetUser() {
        return targetUser;
    }

    public void setTargetUser(UserProfileVTO targetUser) {
        this.targetUser = targetUser;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        FollowToggleVTO followToggleVTO = (FollowToggleVTO) o;
        return Objects.equals(this.targetUserId, followToggleVTO.targetUserId)
                && Objects.equals(this.followed, followToggleVTO.followed)
                && Objects.equals(this.followersCount, followToggleVTO.followersCount)
                && Objects.equals(this.targetUser, followToggleVTO.targetUser);
    }

    @Override
    public int hashCode() {
        return Objects.hash(targetUserId, followed, followersCount, targetUser);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class FollowToggleVTO {\n");
        sb.append("    targetUserId: ").append(toIndentedString(targetUserId)).append("\n");
        sb.append("    followed: ").append(toIndentedString(followed)).append("\n");
        sb.append("    followersCount: ").append(toIndentedString(followersCount)).append("\n");
        sb.append("    targetUser: ").append(toIndentedString(targetUser)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
