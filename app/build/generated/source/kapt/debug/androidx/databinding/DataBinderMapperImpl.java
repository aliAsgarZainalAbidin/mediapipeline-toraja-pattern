package androidx.databinding;

public class DataBinderMapperImpl extends MergedDataBinderMapper {
  DataBinderMapperImpl() {
    addMapper(new id.co.deval.torajapattern.DataBinderMapperImpl());
  }
}
