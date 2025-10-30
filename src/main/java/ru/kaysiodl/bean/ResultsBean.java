package ru.kaysiodl.bean;

import lombok.Getter;
import lombok.Setter;
import ru.kaysiodl.response.Result;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
public class ResultsBean implements Serializable {
    private List<Result> results = new ArrayList<>();

    public void addResult(Result result) {
        results.add(result);
    }

    public void clear() {
        results.clear();
    }

}
