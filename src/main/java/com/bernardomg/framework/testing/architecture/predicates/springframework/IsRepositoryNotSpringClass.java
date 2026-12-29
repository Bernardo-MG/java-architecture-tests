/**
 * The MIT License (MIT)
 * <p>
 * Copyright (c) 2024-2025 the original author or authors.
 * <p>
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 * <p>
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 * <p>
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package com.bernardomg.framework.testing.architecture.predicates.springframework;

import org.springframework.data.repository.Repository;

import com.bernardomg.framework.testing.architecture.predicates.IsSyntheticClass;
import com.tngtech.archunit.base.DescribedPredicate;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.PackageMatcher;

/**
 * Checks if a class is a repository, but not a Spring repository.
 */
public final class IsRepositoryNotSpringClass extends DescribedPredicate<JavaClass> {

    /**
     * Repository package matcher.
     */
    private static final PackageMatcher PACKAGE                 = PackageMatcher.of("..repository..");

    /**
     * Predicate to check if it is a synthetic class.
     */
    private final IsSyntheticClass      syntheticClassPredicate = new IsSyntheticClass();

    public IsRepositoryNotSpringClass() {
        super("repository classes");
    }

    @Override
    public final boolean test(final JavaClass javaClass) {
        return PACKAGE.matches(javaClass.getPackageName()) && (!syntheticClassPredicate.test(javaClass))
                && (!javaClass.isAssignableTo(Repository.class));
    }

}
