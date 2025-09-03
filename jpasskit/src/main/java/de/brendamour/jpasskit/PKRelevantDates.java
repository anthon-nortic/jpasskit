package de.brendamour.jpasskit;

import org.apache.commons.lang3.builder.ToStringBuilder;

import java.io.Serializable;
import java.time.Instant;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize(builder = PKRelevantDatesBuilder.class)
public class PKRelevantDates implements Cloneable, Serializable {

    private static final long serialVersionUID = -8742901234567890123L;

    protected Instant date;
    protected Instant endDate;
    protected Instant startDate;

    protected PKRelevantDates() {
    }

    /**
     * The date and time when the pass becomes relevant.
     * Wallet automatically calculates a relevancy interval from this date.
     *
     * @return date as Instant
     */
    public Instant getDate() {
        return date;
    }

    /**
     * The date and time for the pass relevancy interval to end.
     * Required when providing startDate.
     *
     * @return end date as Instant
     */
    public Instant getEndDate() {
        return endDate;
    }

    /**
     * The date and time for the pass relevancy interval to begin.
     *
     * @return start date as Instant
     */
    public Instant getStartDate() {
        return startDate;
    }

    @Override
    protected PKRelevantDates clone() {
        try {
            return (PKRelevantDates) super.clone();
        } catch (CloneNotSupportedException ex) {
            throw new IllegalStateException("Failed to clone PKRelevantDates instance", ex);
        }
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this);
    }

    public static PKRelevantDatesBuilder builder() {
        return new PKRelevantDatesBuilder();
    }

    public static PKRelevantDatesBuilder builder(PKRelevantDates relevantDates) {
        return builder().of(relevantDates);
    }
}
