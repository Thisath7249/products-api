# Testing notes - Tutorial 8

DigitalProductTest checks the price rule (a negative price is rejected) and the discount rule at both boundaries (0 and 0.20) and just outside them (-0.01 and 0.21), ProductServiceTest checks both the found and not-found paths of findById plus the save and delete calls, and InMemoryProductRepositoryTest checks id assignment, a missing id and delete.

The repository is mocked in ProductServiceTest, so when one of those tests fails the fault is in a business rule inside ProductService and not in storage, and the real storage code is tested separately in InMemoryProductRepositoryTest.

The coverage report showed [FILL IN: your ProductService line coverage, for example 100%] for ProductService, and [FILL IN: what is still not tested, for example findByName and getAllSummaries have no tests yet].
