package io.github.nicolasromeo.immo_api.fixture;

import io.github.nicolasromeo.immo_api.model.Mutation;

import java.math.BigDecimal;

public class MutationFixture {
    public static Mutation createSimpleMutation(final String nomCommune, final String valeurFonciere, final Integer surfaceReelleBati) {
        final Mutation mutation = new Mutation();
        mutation.setNomCommune(nomCommune);
        mutation.setValeurFonciere(new BigDecimal(valeurFonciere));
        mutation.setSurfaceReelleBati(surfaceReelleBati);
        return mutation;
    }
}
