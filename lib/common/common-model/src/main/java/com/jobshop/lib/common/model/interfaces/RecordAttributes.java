package com.jobshop.lib.common.model.interfaces;

import java.io.Serializable;

/** Implemented by enums, so serializable; declared here for {@link com.jobshop.lib.common.model.data.RecordAttribute}. */
public interface RecordAttributes extends Serializable {
    String name();
}
