package com.researchspace.dcd.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Body sent to Digital Commons Data to add a related link to a draft dataset.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DigitalCommonsDataRelatedLinkRequest {

  private String href;

  @JsonProperty("relation_type")
  private String relationType;

  @JsonProperty("source_type")
  private String sourceType;

}
