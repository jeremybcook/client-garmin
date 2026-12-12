package io.github.jeremybcook.client.garmin.weightservice;

import io.github.jeremybcook.client.garmin.Rest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.google.gson.reflect.TypeToken;
import io.github.jeremybcook.client.garmin.model.*;

public class WeightAll {
    private final List<DateWeightDTO> weights;

    private WeightAll(List<DateWeightDTO> weights) {
        this.weights = Collections.unmodifiableList(new ArrayList<>(weights));
    }

    public List<DateWeightDTO> getWeights()         { return weights;            }
    public DateWeightDTO       getWeight(int index) { return weights.get(index); }
    public int                 getWeightCount()     { return weights.size();     }

    /*-----------------------------------------------------------------------*/
    // Builder
    /*-----------------------------------------------------------------------*/

    public static class Get extends Rest.Builder<Get> {
        private String startDate;
        private String endDate;

        public Get startDate(String startDate) { this.startDate = startDate; return this; }
        public Get endDate  (String endDate  ) { this.endDate   = endDate;   return this; }

        public String getUrl() {
            String path = "/weight-service/weight/all/" + path("startDate", startDate) + "/" + path("endDate", endDate) + "";
            return url(path, java.util.Collections.emptyList());
        }

        public WeightAll get() throws Exception {
            List<DateWeightDTO> weights = getJson(getUrl(), new TypeToken<List<DateWeightDTO>>() {}.getType());
            return new WeightAll(weights);
        }
    }
}
