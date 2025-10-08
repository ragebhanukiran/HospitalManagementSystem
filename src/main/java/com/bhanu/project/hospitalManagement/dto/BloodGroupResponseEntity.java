package com.bhanu.project.hospitalManagement.dto;

import com.bhanu.project.hospitalManagement.entity.type.BloodGroup;

import java.util.Objects;


public class BloodGroupResponseEntity {
    BloodGroup bloodGroup;
    Long count;

    public BloodGroupResponseEntity(BloodGroup bloodGroup, Long count) {
        this.bloodGroup = bloodGroup;
        this.count = count;
    }

    public BloodGroupResponseEntity() {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BloodGroupResponseEntity that = (BloodGroupResponseEntity) o;
        return bloodGroup == that.bloodGroup && Objects.equals(count, that.count);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bloodGroup, count);
    }

    @Override
    public String toString() {
        return "BloodGroupResponseEntity{" +
                "bloodGroup=" + bloodGroup +
                ", count=" + count +
                '}';
    }
}
